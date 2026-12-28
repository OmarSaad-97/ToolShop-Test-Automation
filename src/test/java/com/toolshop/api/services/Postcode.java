package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.user.Address;
import com.toolshop.utilities.config.ConfigReader;
import io.restassured.response.Response;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

import static com.toolshop.utilities.helpers.CommonUtilities.putIfPresent;

/**
 * Provides API service methods for looking up address details by postcode.
 *
 * <p>This class encapsulates the Postcode endpoint exposed by the toolshop API. Given a
 * country, a postcode, and an optional house number, the API returns the street, city,
 * state, country, and postcode for that address.</p>
 *
 * <p>The underlying data source is set on the server. By default the server uses a local
 * faker driver. When the server runs with {@code POSTCODE_LOOKUP_DRIVER=http}, it calls an
 * external HTTP service instead, such as a WireMock stub. Test results can therefore depend
 * on server configuration, not only on the request.</p>
 *
 * <p>Parameter limits from the spec: {@code country} up to 40 characters, {@code postcode}
 * up to 10 characters, and {@code house_number} up to 10 characters. The API returns
 * {@code 422} when the content cannot be processed and {@code 502} when the upstream lookup
 * fails.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /postcode-lookup}</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 * @see Address
 */
public class Postcode extends BaseApi {

    /** Base path for the postcode lookup endpoint. */
    private static final String POSTCODE_PATH = ConfigReader.get("postcode.path");

    /**
     * Looks up the address for a country, postcode, and house number.
     *
     * <p>Endpoint: {@code GET /postcode-lookup}</p>
     *
     * <p>{@code country} and {@code postcode} are required. {@code house_number} is optional
     * and is omitted from the request when {@code null}.</p>
     *
     * <p>Returns {@code 200} with a {@link Address} on success, {@code 422}
     * when the input cannot be processed, and {@code 502} when the upstream lookup fails.</p>
     *
     * @param country     country name, up to 40 characters, must not be {@code null}
     * @param postcode    postcode, up to 10 characters, must not be {@code null}
     * @param houseNumber house number, up to 10 characters, or {@code null} to omit
     * @return API response containing the address details
     * @throws NullPointerException if {@code country} or {@code postcode} is {@code null}
     */
    public Response lookup(String country, String postcode, String houseNumber) {

        Objects.requireNonNull(country, "Country must not be null");
        Objects.requireNonNull(postcode, "Postcode must not be null");

        Map<String, Object> params = new LinkedHashMap<>();
        params.put("country", country);
        params.put("postcode", postcode);
        putIfPresent(params, "house_number", houseNumber);

        return get(POSTCODE_PATH, params);
    }

    /**
     * Looks up the address for a country and postcode, without a house number.
     *
     * <p>Endpoint: {@code GET /postcode-lookup}</p>
     *
     * @param country  country name, up to 40 characters, must not be {@code null}
     * @param postcode postcode, up to 10 characters, must not be {@code null}
     * @return API response containing the address details
     * @throws NullPointerException if {@code country} or {@code postcode} is {@code null}
     */
    public Response lookup(String country, String postcode) {
        return lookup(country, postcode, null);
    }

    /**
     * Sends raw query parameters without client-side validation.
     *
     * <p>Use this for negative tests, such as a missing required parameter, or values longer
     * than the spec allows. The validated methods block these cases before the request is sent.</p>
     *
     * @param params raw query parameters, such as {@code Map.of("postcode", "1011")}
     * @return API response for the request as sent
     */
    public Response lookupRaw(Map<String, Object> params) {
        return get(POSTCODE_PATH, params);
    }
}
