package com.toolshop.api.base;

import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.enums.Role;
import com.toolshop.utilities.filters.LoggingFilter;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.File;
import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Provides the foundational API request functionality for the automation
 * framework.
 *
 * <p>This class centralizes the common REST Assured configuration and
 * provides reusable methods for executing HTTP requests.</p>
 *
 * <p>It is designed to be extended by API service classes, allowing them
 * to reuse the same base URL, content type, logging configuration,
 * and request specification.</p>
 *
 * <p>The class also integrates REST Assured logging and Allure reporting
 * filters to capture API request and response information.</p>
 *
 * <p>Configuration properties are loaded from the framework configuration:</p>
 * <ul>
 *     <li>{@code api.base.url} - Base URL of the API.</li>
 *     <li>{@code api.content.type} - Default request content type.</li>
 * </ul>
 *
 * @author Omar Saad
 * @version 1.0
 * @see RestAssured
 * @see RequestSpecification
 * @see Response
 */

public abstract class BaseApi {

    /** Base URL used for all API requests. */
    //private static final String BASE_URL = ConfigReader.get("api.base.url");
    private static final String BASE_URL = ConfigReader.get("api.local.url");

    /** Default content type used for API requests. */
    private static final String CONTENT_TYPE = ConfigReader.get("api.content.type");

    /** Authentication Role. */
    private final Role role;

    // Initialize REST Assured logging and Allure reporting filters.
    static {
        RestAssured.filters(new LoggingFilter(), new AllureRestAssured());
    }

    /** Creates a guest client that sends no token. */
    protected BaseApi() {
        this(Role.GUEST);
    }

    /**
     * Creates a client that acts as the given role.
     *
     * @param role role whose token is attached to every request
     */
    protected BaseApi(Role role) {
        this.role = role;
    }

    /**
     * Creates a request specification with the base URL, JSON content type,
     * and the role's Authorization header when the role is authenticated.
     *
     * @return configured request specification
     */
    protected RequestSpecification spec() {
        RequestSpecification spec = given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);

        if (role.isAuthenticated()) {
            spec.header("Authorization", "Bearer " + TokenManager.getToken(role));
        }
        return spec;
    }

    // -------------------------------------------------------------------------
    // HTTP Request Methods
    // -------------------------------------------------------------------------

    /**
     * Executes an HTTP GET request.
     *
     * @param endpoint API endpoint to send the request to
     * @return response received from the API
     */
    public Response get(String endpoint){
        return  spec().get(endpoint);
    }
    public Response get(String token,String endpoint){

        return  given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON).header("Authorization", "Bearer " + token).get(endpoint);
    }

    /**
     * Executes an HTTP POST request with a request body.
     *
     * @param endpoint API endpoint to send the request to
     * @param payload request body to be serialized and sent
     * @return response received from the API
     */
    public Response post(String endpoint, Object payload){
        return  spec().body(payload).post(endpoint);
    }

    /**
     * Executes an HTTP POST request with no request body.
     *
     * @param endpoint API endpoint to send the request to
     * @return response received from the API
     */
    public Response post(String endpoint){
        return  spec().post(endpoint);
    }

    /**
     * Executes an HTTP PUT request with a request body.
     *
     * @param endpoint API endpoint to send the request to
     * @param payload request body containing the updated resource
     * @return response received from the API
     */
    public Response put(String token,String endpoint, Object payload){
        return   given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON).header("Authorization", "Bearer " + token).body(payload).put(endpoint);
    }
    public Response put(String endpoint, Object payload){
        return   spec().body(payload).put(endpoint);
    }

    /**
     * Executes an HTTP PATCH request with a request body.
     *
     * @param endpoint API endpoint to send the request to
     * @param payload request body containing the fields to update
     * @return response received from the API
     */
    public Response patch(String endpoint, Object payload){
        return  spec().body(payload).patch(endpoint);
    }

    /**
     * Executes an HTTP DELETE request.
     *
     * @param endpoint API endpoint of the resource to delete
     * @return response received from the API
     */
    public Response delete(String endpoint){
        return  spec().delete(endpoint);
    }

    /**
     * Executes an HTTP POST request to upload a file using multipart/form-data.
     *
     * <p>The file is attached to the request under the {@code file} form field.
     * REST Assured automatically generates the multipart content type and boundary.</p>
     *
     * @param endpoint API endpoint to send the request to
     * @param file     file to upload
     * @return response received from the API
     */
    public Response post(String endpoint, File file) {
        return spec().multiPart("file", file)
                .post(endpoint);
    }

    // -------------------------------------------------------------------------
    // HTTP Request Methods with Query Parameters
    // -------------------------------------------------------------------------

    /**
     * Executes an HTTP GET request with query parameters.
     *
     * <p>Query parameters are automatically appended to the endpoint
     * as URL parameters.</p>
     *
     * @param endpoint API endpoint to send the request to
     * @param queryParams map containing the query parameter names and values
     * @return response received from the API
     */
    protected Response get(String endpoint, Map<String, ?> queryParams) {
        return spec().queryParams(queryParams).get(endpoint);
    }

    /**
     * Executes an HTTP QUERY request with a request body.
     *
     * <p>The request body contains the search criteria or parameters
     * used by the API to retrieve matching resources.</p>
     *
     * @param endpoint API endpoint to send the request to
     * @param payload request body containing the query criteria
     * @return response received from the API
     */
    protected Response query(String endpoint, Object payload) {
        return spec().body(payload).query(endpoint);
    }


}
