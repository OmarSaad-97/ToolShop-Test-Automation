package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.product.ProductQueryRequest;
import com.toolshop.api.models.request.product.ProductRequest;
import com.toolshop.api.models.request.QueryRequest;
import com.toolshop.utilities.config.ConfigReader;
import io.restassured.response.Response;
import org.junit.jupiter.params.shadow.de.siegmar.fastcsv.util.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;

import static com.toolshop.utilities.helpers.HelperMethods.putIfPresent;

/**
 * Provides API service methods for managing products.
 *
 * <p>This class encapsulates the Product endpoints exposed by the toolshop API,
 * including product listing with filters, product search, and creating, updating,
 * and deleting products.</p>
 *
 * <p>Filtering is available in two forms. The GET methods send filters as query
 * parameters, and the QUERY methods send the same filters as a JSON request body.
 * Both forms use the same keys:</p>
 * <ul>
 *   <li>{@code by_brand}: brand ID</li>
 *   <li>{@code by_category}: category ID</li>
 *   <li>{@code is_rental}: {@code "true"} or {@code "false"}</li>
 *   <li>{@code between}: price range, such as {@code price,10,30}</li>
 *   <li>{@code sort}: sort expression, such as {@code price,asc} or {@code name,desc}</li>
 *   <li>{@code page}: page number</li>
 * </ul>
 *
 * <p>Product IDs are ULID strings, such as {@code 01MAKMF74CSNGJTCHK35V20PFH}.
 * A numeric ID such as {@code 1} does not match any product and returns {@code 404}.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /products}</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 * @see ProductQueryRequest
 * @see ProductRequest
 */
public class Product extends BaseApi {

    /** Base path for all Product API endpoints. */
    private static final String PRODUCT_PATH = ConfigReader.get("product.path");

    // -------------------------------------------------------------------------
    // Product Retrieval
    // -------------------------------------------------------------------------

    /**
     * Retrieves products using optional filters passed as query parameters.
     *
     * <p>Endpoint: {@code GET /products}</p>
     *
     * <p>Only the filters that have a value are sent. A {@code null} argument is
     * skipped, so the request contains no parameter for that filter.</p>
     *
     * <p>The response is paginated and contains {@code current_page}, {@code data},
     * {@code from}, {@code last_page}, {@code per_page}, {@code to}, and {@code total}.</p>
     *
     * @param byBrand    brand ID, or {@code null} to skip this filter
     * @param byCategory category ID, or {@code null} to skip this filter
     * @param isRental   {@code "true"} or {@code "false"}, or {@code null} to skip this filter
     * @param between    price range such as {@code price,10,30}, or {@code null} to skip
     * @param sort       sort expression such as {@code price,asc}, or {@code null} to skip
     * @param page       page number, or {@code null} to skip
     * @return API response containing the matching products
     */
    public Response searchProducts( String byBrand, String byCategory, String isRental,
                                   String between, String sort, Integer page) {
        Map<String, Object> params = new LinkedHashMap<>();
        putIfPresent(params, "by_brand", byBrand);
        putIfPresent(params, "by_category", byCategory);
        putIfPresent(params, "is_rental", isRental);
        putIfPresent(params, "between", between);
        putIfPresent(params, "sort", sort);
        putIfPresent(params, "page", page);

        return get(PRODUCT_PATH, params);
    }

    /**
     * Retrieves products using optional filters sent as a JSON request body.
     *
     * <p>Endpoint: {@code QUERY /products}</p>
     *
     * <p>This is the HTTP QUERY variant (RFC 10008) of {@code GET /products}. The
     * criteria use the same keys as the GET query parameters. The request must use
     * {@code application/json}, otherwise the API returns {@code 415 Unsupported Media Type}.</p>
     *
     * <p>A filter combination with no matching products returns {@code 200} with an
     * empty {@code data} array and {@code total} set to {@code 0}. For example, the
     * published Swagger sample with {@code by_brand} and {@code by_category} set to
     * {@code "1"} returns no products.</p>
     *
     * @param productQueryRequest request body containing the filter criteria
     * @return API response containing the matching products
     */
    public Response searchProducts(ProductQueryRequest productQueryRequest) {
        return query(PRODUCT_PATH, productQueryRequest);
    }

    /**
     * Retrieves all products without any filters.
     *
     * <p>Endpoint: {@code GET /products}</p>
     *
     * <p>Sends no query parameters, so the API returns the first page of unfiltered products.</p>
     *
     * @return API response containing all products
     */
    public Response getProducts() {
        return get(PRODUCT_PATH);
    }

    /**
     * Retrieves a specific product by its unique identifier.
     *
     * <p>Endpoint: {@code GET /products/{productId}}</p>
     *
     * <p>Returns {@code 404} with {@code "Requested item not found"} when no product
     * matches the ID.</p>
     *
     * @param productId unique identifier of the product (ULID string)
     * @return API response containing the requested product
     */
    public Response getProductById(String productId) {
        return get(PRODUCT_PATH + "/" + productId);
    }

    /**
     * Retrieves the products related to a specific product.
     *
     * <p>Endpoint: {@code GET /products/{productId}/related}</p>
     *
     * <p>The response is an array of {@code ProductResponse} objects. The published
     * Swagger sample for this endpoint returns {@code 500 Internal Server Error}, which
     * the spec does not document. Tests should treat {@code 500} as a possible server
     * defect rather than an expected response.</p>
     *
     * @param productId unique identifier of the product
     * @return API response containing the related products
     */
    public Response getRelatedProducts(String productId) {
        return get(PRODUCT_PATH + "/" + productId + "/related");
    }

    // -------------------------------------------------------------------------
    // Product Search
    // -------------------------------------------------------------------------

    /**
     * Searches for products whose name matches the specified phrase.
     *
     * <p>Endpoint: {@code GET /products/search}</p>
     *
     * <p>The search is performed on the {@code name} column. The {@code q} parameter
     * is required. The {@code page} parameter is always sent, so {@code page=0} is
     * sent when the caller does not pass a value.</p>
     *
     * @param name search phrase to match against product names
     * @param page page number to retrieve
     * @return API response containing the matching products
     */
    public Response searchProductsQuery(String name, int page) {
        return get(PRODUCT_PATH + "/search", Map.of("q", name, "page", page));
    }

    /**
     * Searches for products whose name matches the criteria in a JSON request body.
     *
     * <p>Endpoint: {@code QUERY /products/search}</p>
     *
     * <p>This is the HTTP QUERY variant (RFC 10008) of {@code GET /products/search}.
     * The body uses the same keys as the GET query parameters, for example
     * {@code {"q": "hammer", "page": "1"}}. The {@code q} key is required. The request
     * must use {@code application/json}, otherwise the API returns {@code 415}.</p>
     *
     * @param queryRequest request body containing the search phrase and page number
     * @return API response containing the matching products
     */
    public Response searchProductsQuery(Object queryRequest) {
        return query(PRODUCT_PATH + "/search", queryRequest);
    }

    // -------------------------------------------------------------------------
    // Product Management
    // -------------------------------------------------------------------------

    /**
     * Creates a new product.
     *
     * <p>Endpoint: {@code POST /products}</p>
     *
     * <p>The {@code category_id}, {@code brand_id}, and {@code product_image_id} values
     * must refer to existing records. Referencing a record that does not exist can cause
     * an error. The published Swagger sample sends placeholder IDs and returns
     * {@code 500 "Something went wrong"}, which the spec does not document.</p>
     *
     * @param productRequest request body containing the product details
     * @return API response containing the newly created product
     */
    public Response addNewProduct(ProductRequest productRequest) {
        return post(PRODUCT_PATH, productRequest);
    }

    /**
     * Replaces all editable information for a specific product.
     *
     * <p>Endpoint: {@code PUT /products/{productId}}</p>
     *
     * <p>This is a full update. Fields left out of the body may be reset, so send the
     * complete product, or use {@link partiallyUpdateProduct}
     * to change only some fields.</p>
     *
     * @param productId      unique identifier of the product to update
     * @param productRequest request body containing the updated product details
     * @return API response indicating the result of the update
     */
    public Response updateProduct(String productId, ProductRequest productRequest) {
        return put(PRODUCT_PATH + "/" + productId, productRequest);
    }

    /**
     * Partially updates the information of a specific product.
     *
     * <p>Endpoint: {@code PATCH /products/{productId}}</p>
     *
     * <p>Only the fields that need to be updated should be included in the request
     * body. Fields that are left out keep their current values.</p>
     *
     * @param productId      unique identifier of the product to update
     * @param productRequest request body containing the fields to update
     * @return API response indicating the result of the update
     */
    public Response partiallyUpdateProduct(String productId, ProductRequest productRequest) {
        return patch(PRODUCT_PATH + "/" + productId, productRequest);
    }

    /**
     * Deletes a specific product by its unique identifier.
     *
     * <p>Endpoint: {@code DELETE /products/{productId}}</p>
     *
     * <p>Requires administrator privileges. An unauthenticated request returns
     * {@code 401}. A product that is referenced elsewhere returns {@code 409 Conflict}.
     * A successful deletion returns {@code 204 No Content}.</p>
     *
     * @param productId unique identifier of the product to delete
     * @return API response indicating the result of the deletion
     */
    public Response deleteProduct(String productId) {
        return delete(PRODUCT_PATH + "/" + productId);
    }
}