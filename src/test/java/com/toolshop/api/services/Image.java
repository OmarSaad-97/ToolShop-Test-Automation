package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.response.product.ImageResponse;
import com.toolshop.utilities.config.ConfigReader;
import io.restassured.response.Response;

/**
 * Provides API service methods for retrieving product images.
 *
 * <p>This class encapsulates the Image endpoint exposed by the toolshop API.
 * It returns every image in the catalog, and each image carries its photographer
 * credit, source details, and file information.</p>
 *
 * <p>The endpoint is public and does not require authentication.</p>
 *
 * <p>Each item in the response is an {@code ImageResponse}. An image can be linked
 * to one or more products through the {@code product_image} field of a product.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /images}</p>
 *
 * @author &lt;your name&gt;
 * @version 1.0
 * @see BaseApi
 * @see ImageResponse
 */
public class Image extends BaseApi {

    /** Base path for all Image API endpoints. */
    private static final String IMAGE_PATH = ConfigReader.get("image.path");

    /**
     * Retrieves all product images.
     *
     * <p>Endpoint: {@code GET /images}</p>
     *
     * <p>Returns {@code 200} with a JSON array of {@code ImageResponse} objects. The
     * spec defines {@code 404} and {@code 405} responses for this route, but it gives no
     * example of when they occur. Treat them as unexpected in tests.</p>
     *
     * @return API response containing a list of all images
     */
    public Response getImages(){
        return get(IMAGE_PATH );
    }

}
