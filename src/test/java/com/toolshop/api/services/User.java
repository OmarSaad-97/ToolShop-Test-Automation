package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.QueryRequest;
import com.toolshop.api.models.request.user.UserRequest;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.enums.Role;
import io.restassured.response.Response;

import java.util.Map;

/**
 * Provides API service methods for managing user accounts.
 *
 * <p>This class encapsulates the User endpoints exposed by the toolshop API,
 * including user registration, authentication, profile management,
 * password management, and user search operations.</p>
 *
 * <p>Authentication-related methods ({@link #login(Object)}, {@link #logout()},
 * {@link #refresh()}) manage the session token. Most other methods require the
 * caller to be authenticated, and {@link #deleteUserById(String)} requires
 * administrator privileges.</p>
 *
 * <p>Search is performed on the {@code first_name}, {@code last_name}, and
 * {@code city} columns. The GET search sends the phrase as {@code q}, and the
 * QUERY search sends the same key in a JSON body.</p>
 *
 * <p>Request bodies are passed as {@code Object} so that tests can send either a
 * POJO or a raw map. Use a POJO when you want compile-time field checks.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /users}</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 */
public class User extends BaseApi {

    /** Base path for all User API endpoints. */
    private static final String USER_PATH = ConfigReader.get("user.path");

    public User(Role role) {
        super(role);
    }

    public User() {
    }

    // -------------------------------------------------------------------------
    // User Authentication
    // -------------------------------------------------------------------------

    /**
     * Authenticates a user using their login credentials.
     *
     * <p>Endpoint: {@code POST /users/login}</p>
     *
     * @param LoginRequest request body containing the user's email and password
     * @return API response containing the authentication token
     */
    public Response login(Object LoginRequest){
        return post(USER_PATH + "/login", LoginRequest);
    }

    /**
     * Registers a new user account.
     *
     * <p>Endpoint: {@code POST /users/register}</p>
     *
     * @param UserRequest request body containing the user's registration information
     * @return API response containing the newly registered user details
     */
    public Response register(Object UserRequest){
        return post(USER_PATH + "/register", UserRequest);
    }

    /**
     * Logs out the currently authenticated user and invalidates their token.
     *
     * <p>Endpoint: {@code GET /users/logout}</p>
     *
     * @return API response confirming the logout operation
     */
    public Response logout(){
        return get(USER_PATH + "/logout");
    }

    /**
     * Retrieves a refreshed authentication token.
     *
     * <p>Endpoint: {@code GET /users/refresh}</p>
     *
     * @return API response containing the refreshed authentication token
     */
    public Response refresh(){
        return get(USER_PATH + "/refresh");
    }

    // -------------------------------------------------------------------------
    // Password Management
    // -------------------------------------------------------------------------

    /**
     * Requests a password reset for the specified user.
     *
     * <p>Endpoint: {@code POST /users/forgot-password}</p>
     *
     * <p>The request body must contain the user's email address.</p>
     *
     * @param ForgotPasswordRequest request body containing the user's email
     * @return API response indicating the result of the password reset request
     */
    public Response forgotPassword(Object ForgotPasswordRequest){
        return post(USER_PATH + "/forgot-password", ForgotPasswordRequest);
    }

    /**
     * Changes the password of the currently authenticated user.
     *
     * <p>Endpoint: {@code POST /users/change-password}</p>
     *
     * <p>The request body contains the current password, new password,
     * and new password confirmation.</p>
     *
     * @param ChangePasswordRequest request body containing password information
     * @return API response indicating the result of the password change
     */
    public Response changePassword(Object ChangePasswordRequest ){
        return post(USER_PATH + "/change-password", ChangePasswordRequest);
    }

    // -------------------------------------------------------------------------
    // User Retrieval
    // -------------------------------------------------------------------------

    /**
     * Retrieves all users.
     *
     * <p>Endpoint: {@code GET /users}</p>
     *
     * @return API response containing the paginated list of users
     */
    public Response getAllUsers(){
        return get(USER_PATH);
    }

    /**
     * Retrieves the profile of the currently authenticated user.
     *
     * <p>Endpoint: {@code GET/users/me}</p>
     *
     * @return API response containing the current user's information
     */
    public Response getMe(){
        return get(USER_PATH + "/me");
    }
    public Response getMe(String token){
        return get(token,USER_PATH + "/me");
    }

    /**
     * Retrieves a specific user by their unique identifier.
     *
     * <p>Endpoint: {@code GET/users/userId}</p>
     *
     * @param userId unique identifier of the user
     * @return API response containing the requested user information
     */
    public Response getUserById(String userId){
        return get(USER_PATH + "/" + userId);
    }

    // -------------------------------------------------------------------------
    // User Management
    // -------------------------------------------------------------------------

    /**
     * Updates all editable information for a specific user.
     *
     * <p>Endpoint: {@code PUT /users/{userId}}</p>
     *
     * @param userId unique identifier of the user to update
     * @param UserRequest request body containing the updated user information
     * @return API response indicating the result of the update operation
     */
    public Response updateUserById(String userId, Object UserRequest){
        return put(USER_PATH + "/" + userId, UserRequest);
    }
    public Response updateUserById(String token,String userId, Object UserRequest){
        return put(token,USER_PATH + "/" + userId, UserRequest);
    }

    /**
     * Partially updates the information of a specific user.
     *
     * <p>Endpoint: {@code PATCH /users/{userId}}</p>
     *
     * <p>Only the fields that need to be updated should be included
     * in the request body.</p>
     *
     * @param userId unique identifier of the user to update
     * @param UserRequest request body containing the fields to be updated
     * @return API response indicating the result of the update operation
     */
    public Response partiallyUpdateUserById(String userId,  Object UserRequest){
        return patch(USER_PATH + "/" + userId, UserRequest);
    }

    /**
     * Deletes a specific user by their unique identifier.
     *
     * <p>Endpoint: {@code DELETE /users/userId}</p>
     *
     * <p>Requires administrator privileges.</p>
     *
     * @param userId unique identifier of the user to delete
     * @return API response indicating the result of the deletion
    */
    public Response deleteUserById(String userId){
        return delete(USER_PATH + "/" + userId);
    }

    // -------------------------------------------------------------------------
    // User Search
    // -------------------------------------------------------------------------

    /**
     * Searches for users matching the specified search query and page.<p>
     *
     * Search is performed on the first_name, last_name, or city column
     *
     * <p>Endpoint: {@code GET /users/search}</p>
     *
     * @param query search phrase
     * @param page page number to retrieve
     * @return API response containing matching users
     */
    public Response searchUsers(String query,  int page) {
        return get(USER_PATH +"/search" , Map.of("q", query, "page", page));

    }

    /**
     * Searches for users matching the specified search criteria.<p>
     *
     * Search is performed on the first_name, last_name, or city column
     *
     * <p>Endpoint: {@code QUERY /users/search}</p>
     *
     * <p>The request body contains the search criteria used to filter
     * users based on the supported search fields.</p>
     *
     * @param queryRequest request body containing the user search criteria
     * @return API response containing the matching users
     */
    public Response searchUsers(QueryRequest  queryRequest) {
        return query(USER_PATH + "/search", queryRequest);
    }















}
