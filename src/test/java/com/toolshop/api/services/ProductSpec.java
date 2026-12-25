package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.productspec.ProductSpecRequest;
import com.toolshop.api.models.response.productspec.ProductSpecSummary;
import com.toolshop.utilities.config.ConfigReader;
import io.restassured.response.Response;

/**
 * Provides API service methods for managing product specifications.
 *
 * <p>A specification is a named attribute of a product, such as {@code Length}
 * with a value of {@code 180} and a unit of {@code mm}. Specifications belong to
 * one product, and the API also exposes a list of distinct spec names with all of
 * their values across the catalog.</p>
 *
 * <p>Endpoints are split across two base paths:</p>
 * <ul>
 *   <li>Product-scoped specs: {@code /products/{productId}/specs}</li>
 *   <li>Catalog-wide spec names: {@code /product-specs/names}</li>
 * </ul>
 *
 * <p>Creating, updating, and deleting specs require an authenticated user. Reading
 * specs does not.</p>
 *
 * <p>Request bodies use the keys {@code spec_name}, {@code spec_value}, and
 * {@code spec_unit}. The Swagger create example does not include {@code product_id}
 * because it comes from the path. {@code spec_unit} may be {@code null}.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 * @see ProductSpecRequest
 */
public class ProductSpec extends BaseApi {

    /** Base path for all ProductSpec and Product API endpoints. */
    private static final String PRODUCT_SPEC_PATH = ConfigReader.get("product.spec.path");
    private static final String PRODUCT_PATH = ConfigReader.get("product.path");

    /**
     * Retrieves all specifications for a product.
     *
     * <p>Endpoint: {@code GET /products/{productId}/specs}</p>
     *
     * <p>Returns {@code 200} with a JSON array of specifications. An unknown product ID
     * returns an empty array, not {@code 404}.</p>
     *
     * @param productId unique identifier of the product (ULID string)
     * @return API response containing the product's specifications
     */
    public Response getProductSpecs(String productId){
        return get(PRODUCT_PATH + "/" + productId + "/specs");
    }

    /**
     * Adds a new specification to a product.
     *
     * <p>Endpoint: {@code POST /products/{productId}/specs}</p>
     *
     * <p>Requires an authenticated user. Returns {@code 201 Created} on success,
     * {@code 401} when the user is not authenticated, and {@code 422} when the
     * server cannot process the content.</p>
     *
     * @param productId   unique identifier of the product that receives the spec
     * @param specRequest request body containing the spec name, value, and optional unit
     * @return API response containing the created specification
     */
    public Response addSpec(String productId, ProductSpecRequest specRequest){
        return post(PRODUCT_PATH + "/" + productId + "/specs", specRequest);
    }

    /**
     * Retrieves a specific specification of a product.
     *
     * <p>Endpoint: {@code GET /products/{productId}/specs/{specId}}</p>
     *
     * <p>Returns {@code 200} with a single specification object.</p>
     *
     * @param productId unique identifier of the product
     * @param specId   unique identifier of the specification
     * @return API response containing the requested specification
     */
    public Response getSpec(String productId, String specId){
        return get(PRODUCT_PATH + "/" + productId + "/specs/" + specId);
    }

    /**
     * Updates an existing specification of a product.
     *
     * <p>Endpoint: {@code PUT /products/{productId}/specs/{specId}}</p>
     *
     * <p>Requires an authenticated user. Returns {@code 200} with {@code {"success": true}}
     * on success, {@code 401} when the user is not authenticated, and {@code 422} when the
     * server cannot process the content. The request body contains only the spec name,
     * value, and unit, not {@code product_id}.</p>
     *
     * @param productId   unique identifier of the product
     * @param specId      unique identifier of the specification to update
     * @param specRequest request body containing the updated spec name, value, and unit
     * @return API response indicating the result of the update
     */
    public Response updateSpec(String productId, String specId, ProductSpecRequest specRequest){
        return put(PRODUCT_PATH + "/" + productId + "/specs/" + specId,  specRequest);
    }

    /**
     * Deletes a specification from a product.
     *
     * <p>Endpoint: {@code DELETE /products/{productId}/specs/{specId}}</p>
     *
     * <p>Requires an authenticated user. Returns {@code 204 No Content} on success and
     * {@code 401} when the user is not authenticated.</p>
     *
     * @param productId unique identifier of the product
     * @param specId    unique identifier of the specification to delete
     * @return API response confirming the deletion
     */
    public Response deleteSpec(String productId, String specId){
        return delete(PRODUCT_PATH + "/" + productId + "/specs/" + specId);
    }

    /**
     * Retrieves all distinct specification names with their values, across all products.
     *
     * <p>Endpoint: {@code GET /product-specs/names}</p>
     *
     * <p>Returns {@code 200} with a JSON array. Each item contains a {@code name}, a list of
     * {@code values}, and a {@code unit} that may be {@code null}. Use
     * {@link ProductSpecSummary} to deserialize the array.</p>
     *
     * @return API response containing the distinct spec names and values
     */
    public Response getAllSpecValues(){
        return get(PRODUCT_SPEC_PATH + "/names");
    }



}
