package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.ItemRequest;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.enums.Role;
import io.restassured.response.Response;


/**
 * Provides API service methods for managing shopping carts.
 *
 * <p>This class encapsulates the Cart endpoints exposed by the toolshop API,
 * including creating a cart, adding and updating items, retrieving a cart,
 * and removing items or the whole cart.</p>
 *
 * <p>Cart endpoints do not require authentication. A cart is identified by the
 * ID returned from {@link #createCart()}, and that ID must be passed to every
 * other method in this class.</p>
 *
 * <p>Item requests use the keys {@code product_id} and {@code quantity}. Product
 * IDs are ULID strings, such as {@code 01HHJC7RERZ0M3VDGS6X9HM33A}.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /carts}</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 */
public class Cart extends BaseApi {

    private static final String CART_PATH = ConfigReader.get("cart.path");

    public Cart() {
    }

    public Cart(Role role) {
        super(role);
    }

    /**
     * Creates a new shopping cart.
     *
     * <p>Endpoint: {@code POST /carts}</p>
     *
     * @return API response containing the newly created cart ID
     */
    public Response createCart(){
        return post(CART_PATH);
    }

    /**
     * Adds a product to the specified cart.
     *
     * <p>Endpoint: {@code POST /carts/{cartId}}</p>
     *
     * @param cartId      unique identifier of the cart
     * @param itemRequest request body containing the product ID and quantity
     * @return API response indicating whether the item was added
     */
    public Response addItemToCart(String cartId, Object itemRequest){
        return post(CART_PATH + "/" + cartId, itemRequest);
    }

    /**
     * Retrieves the specified shopping cart.
     *
     * <p>Endpoint: {@code GET /carts/{cartId}}</p>
     *
     * @param cartId unique identifier of the cart
     * @return API response containing the cart details
     */
    public Response getCart(String cartId){
        return get(CART_PATH + "/" + cartId);
    }

    /**
     * Deletes the specified shopping cart.
     *
     * <p>Endpoint: {@code DELETE /carts/{cartId}}</p>
     *
     * @param cartId unique identifier of the cart
     * @return API response confirming the deletion
     */
    public Response deleteCart(String cartId){
        return delete(CART_PATH + "/" + cartId);
    }

    /**
     * Updates the quantity of a product in the specified cart.
     *
     * <p>Endpoint: {@code PUT /carts/{cartId}/product/quantity}</p>
     *
     * @param cartId      unique identifier of the cart
     * @param itemRequest request body containing the product ID and new quantity
     * @return API response confirming the quantity update
     */
    public Response updateItemQuantity(String cartId, Object itemRequest){
        return put(CART_PATH + "/" + cartId + "/product/quantity",  itemRequest);
    }

    /**
     * Removes a specific product from the specified cart.
     *
     * <p>Endpoint: {@code DELETE /carts/{cartId}/product/{productId}}</p>
     *
     * @param cartId    unique identifier of the cart
     * @param productId unique identifier of the product to remove
     * @return API response confirming the product removal
     */
    public Response deleteProductFromCart(String cartId,String productId ){
        return delete(CART_PATH + "/" + cartId + "/product/" + productId);
    }







}
