package com.toolshop.api.base;

import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.enums.Role;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static io.restassured.RestAssured.given;

/**
 * Logs in once per {@link Role}, caches the access token, and refreshes it before it expires.
 *
 * <p>The API returns an {@code expires_in} value in seconds with each login. This class
 * stores the time at which each token should be replaced, which is shortly before the
 * token actually expires. A request therefore never receives a token that has already
 * expired, even in long test runs.</p>
 *
 * <p>The refresh point is {@code expires_in} minus a safety margin of 15 seconds. For very
 * short lifetimes, the margin is capped at half the lifetime so that the token remains
 * usable for at least part of its life.</p>
 *
 * <p>The cache is held in a static map, so every test in the same JVM run shares it. Each
 * role logs in at most once per run unless its token nears expiry or is removed with
 * {@link #invalidate(Role)}.</p>
 *
 * <p>Refresh and login are performed inside {@link ConcurrentHashMap#compute}, which locks the
 * entry for one role. If two parallel tests need the same role at the same moment, only one of
 * them logs in, and the other receives the new token.</p>
 *
 * <p>The login request is sent directly with REST Assured, not through {@code BaseApi} or the
 * {@code Users} service. This avoids a loop, because {@code BaseApi} calls this class to obtain
 * a token.</p>
 *
 * <p>Configuration keys used:</p>
 * <ul>
 *     <li>{@code api.base.url} - base URL of the API</li>
 *     <li>{@code users.path} - base path of the users endpoints, for example {@code /users}</li>
 *     <li>{@code <prefix>.email} and {@code <prefix>.password} - read through {@link Role}</li>
 * </ul>
 *
 * @author Omar Saad
 * @version 1.0
 * @see Role
 */
public final class TokenManager {

    /** How long before expiry a token is replaced. Capped at half the token lifetime. */
    private static final Duration SAFETY_MARGIN = Duration.ofSeconds(15);

    /**
     * Lifetime assumed when the login response has no {@code expires_in} field.
     * Short on purpose, so that a missing value causes more logins, not stale tokens.
     */
    private static final long DEFAULT_LIFETIME_SECONDS = 60;

    /** Cached tokens, one entry per role. */
    private static final Map<Role, CachedToken> TOKENS = new ConcurrentHashMap<>();

    private TokenManager() {
    }

    /**
     * Returns a valid access token for the role.
     *
     * <p>The cached token is returned if it is still well within its lifetime. Otherwise, a
     * new login is performed, the new token replaces the old one, and it is returned.</p>
     *
     * @param role authenticated role, must not be {@link Role#GUEST}
     * @return a valid access token for the role
     * @throws IllegalArgumentException if {@code role} is {@link Role#GUEST}
     * @throws IllegalStateException    if the login request fails or returns no token
     */
    public static String getToken(Role role) {
        if (!role.isAuthenticated()) {
            throw new IllegalArgumentException("Role " + role + " is not authenticated and has no token");
        }

        return TOKENS.compute(role, (key, cached) -> {
            if (cached == null || !cached.isValidAt(Instant.now())) {
                return login(key);
            }
            return cached;
        }).getValue();
    }

    /**
     * Removes the cached token for a role, so the next {@link #getToken(Role)} call logs in again.
     *
     * <p>This only clears the local copy. The server is not notified, so the old token may remain
     * valid there until it expires.</p>
     *
     * @param role role whose cached token should be removed
     */
    public static void invalidate(Role role) {
        TOKENS.remove(role);
    }

    /**
     * Sends the login request for a role and builds the cache entry.
     *
     * <p>The time is recorded before the request is sent. This makes the expiry estimate
     * slightly earlier than the server's own, which is the safe direction.</p>
     *
     * @param role role to log in as
     * @return cache entry holding the token and its refresh time
     * @throws IllegalStateException if the response status is not {@code 200} or no token is returned
     */
    private static CachedToken login(Role role) {
        Instant requestStarted = Instant.now();

        Response response = given()
                .baseUri(ConfigReader.get("api.base.url"))
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(Map.of("email", role.email(), "password", role.password()))
                .post(ConfigReader.get("users.path") + "/login");

        if (response.statusCode() != 200) {
            throw new IllegalStateException(
                    "Login failed for " + role + " with status " + response.statusCode());
        }

        // Confirm this key against the live login response.
        String token = response.jsonPath().getString("access_token");
        if (token == null || token.isEmpty()) {
            throw new IllegalStateException("Login for " + role + " returned no access_token");
        }

        long lifetimeSeconds = readLifetimeSeconds(response);
        Duration margin = Duration.ofSeconds(Math.min(SAFETY_MARGIN.getSeconds(), lifetimeSeconds / 2));
        Instant refreshAt = requestStarted.plusSeconds(lifetimeSeconds).minus(margin);

        return new CachedToken(token, refreshAt);
    }

    /**
     * Reads {@code expires_in} from the login response, in seconds.
     *
     * <p>Accepts a number or a numeric string. Falls back to {@link #DEFAULT_LIFETIME_SECONDS}
     * when the field is missing or cannot be parsed.</p>
     *
     * @param response login response
     * @return token lifetime in seconds
     */
    private static long readLifetimeSeconds(Response response) {
        Object raw = response.jsonPath().get("expires_in");
        if (raw == null) {
            return DEFAULT_LIFETIME_SECONDS;
        }
        try {
            return Long.parseLong(String.valueOf(raw).trim());
        } catch (NumberFormatException e) {
            return DEFAULT_LIFETIME_SECONDS;
        }
    }

    /**
     * A cached access token together with the time at which it should be replaced.
     */
    private static final class CachedToken {

        private final String value;
        private final Instant refreshAt;

        CachedToken(String value, Instant refreshAt) {
            this.value = value;
            this.refreshAt = refreshAt;
        }

        String getValue() {
            return value;
        }

        /**
         * @param now current time
         * @return {@code true} if the token can still be used at {@code now}
         */
        boolean isValidAt(Instant now) {
            return now.isBefore(refreshAt);
        }
    }




}