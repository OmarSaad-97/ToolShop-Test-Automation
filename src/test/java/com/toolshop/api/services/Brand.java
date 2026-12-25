package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.BrandRequest;
import com.toolshop.utilities.config.ConfigReader;
import io.restassured.response.Response;

import java.util.Map;

/**
 * Provides API service methods for managing product brands.
 *
 * <p>This class encapsulates the Brand endpoints exposed by the toolshop API,
 * including listing, creating, retrieving, updating, deleting, and searching brands.</p>
 *
 * <p>Brands are identified by a string ID. Creating a brand whose name or slug
 * already exists returns {@code 409 Conflict}. Deleting a brand requires
 * administrator privileges.</p>
 *
 * <p>Brand search is performed on the {@code name} column. The GET search sends the
 * phrase as the {@code q} query parameter, and the QUERY search sends the same key
 * in a JSON body.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /brands}</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 * @see BrandRequest
 */
public class Brand extends BaseApi {

    private static final String BRAND_PATH = ConfigReader.get("brand.path");

    /**
     * Retrieves all available brands.
     *
     * <p>Endpoint: {@code GET /brands}</p>
     *
     * @return API response containing the list of brands
     */
    public Response getBrands(){
        return get(BRAND_PATH);
    }

    /**
     * Creates a new brand.
     *
     * <p>Endpoint: {@code POST /brands}</p>
     *
     * @param brandRequest request body containing the brand details
     * @return API response containing the created brand details
     */
    public Response createBrand(BrandRequest brandRequest)
    {
        return post(BRAND_PATH, brandRequest);
    }

    /**
     * Retrieves a brand by its unique identifier.
     *
     * <p>Endpoint: {@code GET /brands/{brandId}}</p>
     *
     * @param brandId unique identifier of the brand
     * @return API response containing the requested brand
     */
    public Response getBrandById(String brandId)
    {
        return get(BRAND_PATH + "/" + brandId);
    }

    /**
     * Updates an existing brand.
     *
     * <p>Endpoint: {@code PUT /brands/{brandId}}</p>
     *
     * @param brandId      unique identifier of the brand
     * @param brandRequest request body containing the updated brand details
     * @return API response containing the updated brand
     */
    public Response updateBrand(String brandId, BrandRequest brandRequest)
    {
        return put(BRAND_PATH + "/" + brandId, brandRequest);
    }

    /**
     * Deletes an existing brand.
     *
     * <p>Endpoint: {@code DELETE /brands/{brandId}}</p>
     *
     * @param brandId unique identifier of the brand to delete
     * @return API response confirming the deletion
     */
    public Response deleteBrand(String brandId)
    {
        return delete(BRAND_PATH + "/" + brandId);
    }

    /**
     * Partially updates an existing brand.
     *
     * <p>Endpoint: {@code PATCH /brands/{brandId}}</p>
     *
     * @param brandId      unique identifier of the brand
     * @param brandRequest request body containing the fields to update
     * @return API response containing the updated brand
     */
    public Response partiallyUpdateBrand(String brandId, BrandRequest brandRequest)
    {
        return patch(BRAND_PATH + "/" + brandId, brandRequest);
    }

    /**
     * Searches for brands using a name query.
     *
     * <p>Endpoint: {@code GET /brands/search}</p>
     *
     * @param name brand name or search term
     * @return API response containing the matching brands
     */
    public Response searchBrands(String name) {
        return get(BRAND_PATH +"/search" , Map.of("q", name));

    }

    /**
     * Searches for brands using a QUERY request body.
     *
     * <p>Endpoint: {@code QUERY /brands/search}</p>
     *
     * @param brandName request body containing the brand search criteria (name)
     * @return API response containing the matching brands
     */
    public Response searchBrands(Object brandName) {
        return query(BRAND_PATH + "/search", brandName);
    }


}
