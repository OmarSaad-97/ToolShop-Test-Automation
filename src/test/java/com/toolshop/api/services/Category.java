package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.CategoryRequest;
import com.toolshop.utilities.config.ConfigReader;
import io.restassured.response.Response;

import java.util.Map;

/**
 * Provides API service methods for managing product categories.
 *
 * <p>This class encapsulates the Category endpoints exposed by the toolshop API,
 * including retrieving the category tree, searching categories, and creating,
 * updating, and deleting categories.</p>
 *
 * <p>Categories are hierarchical. A category may have a parent and any number of
 * sub-categories, so the tree endpoints return nested structures.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /categories}</p>
 *
 * @author &lt;your name&gt;
 * @version 1.0
 * @see BaseApi
 * @see CategoryRequest
 */
public class Category extends BaseApi {

    /** Base path for all Category API endpoints. */
    private static final String CATEGORY_PATH = ConfigReader.get("category.path");

    // -------------------------------------------------------------------------
    // Category Tree Retrieval
    // -------------------------------------------------------------------------

    /**
     * Retrieves the category tree, filtered to the sub-categories of a parent category.
     *
     * <p>Endpoint: {@code GET /categories/tree?by_category_slug={slug}}</p>
     *
     * <p>The parent is identified by its slug. The response is a list of
     * {@code CategoryTreeResponse} objects, each containing its nested sub-categories.</p>
     *
     * @param parentCategorySlug slug of the parent category, such as {@code hand-tools}
     * @return API response containing the matching category tree
     */
    public Response searchCategoriesByParent(String parentCategorySlug) {
        return get(CATEGORY_PATH + "/tree", Map.of("by_category_slug", parentCategorySlug));
    }

    /**
     * Retrieves the category tree, filtered to the sub-categories of a parent category,
     * using the HTTP QUERY method with a JSON request body.
     *
     * <p>Endpoint: {@code QUERY /categories/tree}</p>
     *
     * <p>The criteria are sent as a JSON body using the same keys as the GET query
     * parameters. The request must use {@code application/json}.</p>
     *
     * @param parentCategorySlug request body containing the {@code by_category_slug} criterion
     * @return API response containing the matching category tree
     */
    public Response searchCategoriesById(Object parentCategorySlug) {
        return query(CATEGORY_PATH + "/tree", parentCategorySlug);
    }

    /**
     * Retrieves the full category tree for a single category, including its sub-categories.
     *
     * <p>Endpoint: {@code GET /categories/tree/{categoryId}}</p>
     *
     * @param categoryId unique identifier of the category
     * @return API response containing the category and its nested sub-categories
     */
    public Response searchCategoriesById(String categoryId) {
        return get(CATEGORY_PATH + "/tree/" + categoryId);
    }

    // -------------------------------------------------------------------------
    // Category Retrieval
    // -------------------------------------------------------------------------

    /**
     * Retrieves all categories.
     *
     * <p>Endpoint: {@code GET /categories}</p>
     *
     * @return API response containing a list of all categories
     */
    public Response getCategories() {
        return get(CATEGORY_PATH);
    }

    // -------------------------------------------------------------------------
    // Category Search
    // -------------------------------------------------------------------------

    /**
     * Searches for categories whose name matches the specified phrase.
     *
     * <p>Endpoint: {@code GET /categories/search?q={name}}</p>
     *
     * <p>The search is performed on the {@code name} column. The response is a flat
     * list of categories, not a tree.</p>
     *
     * @param categoryName search phrase to match against category names
     * @return API response containing the matching categories
     */
    public Response searchCategoriesByName(String categoryName) {
        return get(CATEGORY_PATH + "/search", Map.of("q", categoryName));
    }

    /**
     * Searches for categories whose name matches the specified phrase, using the
     * HTTP QUERY method with a JSON request body.
     *
     * <p>Endpoint: {@code QUERY /categories/search}</p>
     *
     * <p>The search phrase is sent as the {@code q} key in a JSON body. The request
     * must use {@code application/json}.</p>
     *
     * @param categoryName request body containing the {@code q} search phrase
     * @return API response containing the matching categories
     */
    public Response searchCategoriesByName(Object categoryName) {
        return query(CATEGORY_PATH + "/search", categoryName);
    }

    // -------------------------------------------------------------------------
    // Category Management
    // -------------------------------------------------------------------------

    /**
     * Creates a new category.
     *
     * <p>Endpoint: {@code POST /categories}</p>
     *
     * <p>On success the API returns {@code 201 Created} with the new category.
     * A duplicate category returns {@code 409 Conflict}.</p>
     *
     * @param categoryRequest request body containing the category name, slug,
     *                        and optional parent identifier
     * @return API response containing the newly created category
     */
    public Response storeNewCategory(CategoryRequest categoryRequest) {
        return post(CATEGORY_PATH, categoryRequest);
    }

    /**
     * Replaces all editable information for a specific category.
     *
     * <p>Endpoint: {@code PUT /categories/{categoryId}}</p>
     *
     * @param categoryId unique identifier of the category to update
     * @param categoryRequest request body containing the updated category information
     * @return API response indicating the result of the update operation
     */
    public Response updateCategory(String categoryId, CategoryRequest categoryRequest) {
        return put(CATEGORY_PATH + "/" + categoryId, categoryRequest);
    }

    /**
     * Partially updates the information of a specific category.
     *
     * <p>Endpoint: {@code PATCH /categories/{categoryId}}</p>
     *
     * <p>Only the fields that need to be updated should be included in the request body.</p>
     *
     * @param categoryId unique identifier of the category to update
     * @param categoryRequest request body containing the fields to be updated
     * @return API response indicating the result of the update operation
     */
    public Response partiallyUpdateCategory(String categoryId, CategoryRequest categoryRequest) {
        return patch(CATEGORY_PATH + "/" + categoryId, categoryRequest);
    }

    /**
     * Deletes a specific category by its unique identifier.
     *
     * <p>Endpoint: {@code DELETE /categories/{categoryId}}</p>
     *
     * <p>Requires administrator privileges.</p>
     *
     * @param categoryId unique identifier of the category to delete
     * @return API response indicating the result of the deletion
     */
    public Response deleteCategory(String categoryId) {
        return delete(CATEGORY_PATH + "/" + categoryId);
    }
}