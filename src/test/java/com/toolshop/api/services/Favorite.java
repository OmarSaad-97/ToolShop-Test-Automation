package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.FavoriteRequest;
import com.toolshop.api.models.response.favorite.FavoriteResponse;
import com.toolshop.api.models.response.favorite.FavoriteWithProductResponse;
import com.toolshop.utilities.config.ConfigReader;
import io.restassured.response.Response;

/**
 * Provides API service methods for managing a user's favorite products.
 *
 * <p>This class encapsulates the Favorite endpoints exposed by the toolshop API,
 * including listing, adding, retrieving, and removing favorites. A favorite links
 * the current user to one product.</p>
 *
 * <p>Every method requires an authenticated user with the user role. A request
 * without a valid token returns {@code 401}. Favorites belong to the user who
 * created them, so a user only sees and removes their own favorites.</p>
 *
 * <p>Adding a favorite takes a {@link FavoriteRequest} containing the
 * {@code product_id}. Favorite IDs and product IDs are ULID strings.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /favorites}</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 * @see FavoriteRequest
 * @see FavoriteResponse
 * @see FavoriteWithProductResponse
 */
public class Favorite extends BaseApi {

    private static final String FAVORITE_PATH = ConfigReader.get("favorite.path");

    /**
     * Retrieves all favorites of the current user, with each product embedded.
     *
     * <p>Endpoint: {@code GET /favorites}</p>
     *
     * <p>Requires the user role. Returns {@code 200} with an array of
     * {@code FavoriteWithProductResponse} objects. Returns {@code 401} when the user is
     * not authenticated.</p>
     *
     * @return API response containing the current user's favorites
     */
    public Response getAllFavorites(){
        return get(FAVORITE_PATH);
    }

    /**
     * Adds a product to the current user's favorites.
     *
     * <p>Endpoint: {@code POST /favorites}</p>
     *
     * <p>Requires the user role. The request body contains only the {@code product_id}.
     * The Swagger definition documents {@code 200} for success, not {@code 201}. The
     * response is a {@code FavoriteResponse}.</p>
     *
     * <p>Returns {@code 409 Conflict} when the product is already in the user's favorites.
     * Returns {@code 422} when the server cannot process the content, for example when
     * the product does not exist.</p>
     *
     * @param favoriteRequest request body containing the ID of the product to favorite
     * @return API response containing the created favorite
     */
    public Response addNewFavorites(FavoriteRequest favoriteRequest){
        return post(FAVORITE_PATH, favoriteRequest);
    }

    /**
     * Retrieves a specific favorite of the current user by its unique identifier.
     *
     * <p>Endpoint: {@code GET /favorites/{favoriteId}}</p>
     *
     * <p>Requires the user role. Returns {@code 200} with a {@code FavoriteResponse}.
     * Returns {@code 401} when the user is not authenticated and {@code 404} when no
     * favorite matches the ID.</p>
     *
     * @param favoriteId unique identifier of the favorite (ULID string)
     * @return API response containing the requested favorite
     */
    public Response getFavoriteById(String favoriteId){
        return get(FAVORITE_PATH + "/" + favoriteId);
    }

    /**
     * Removes a specific favorite from the current user's favorites.
     *
     * <p>Endpoint: {@code DELETE /favorites/{favoriteId}}</p>
     *
     * <p>Requires the user role. Returns {@code 204 No Content} on success. Returns
     * {@code 401} when the user is not authenticated, {@code 404} when no favorite
     * matches the ID, and {@code 409} when the favorite cannot be removed because it
     * is in use elsewhere.</p>
     *
     * @param favoriteId unique identifier of the favorite to remove
     * @return API response confirming the deletion
     */
    public Response deleteFavorite(String favoriteId){
        return delete(FAVORITE_PATH + "/" + favoriteId);
    }

}
