package com.toolshop.api.tests;

import com.toolshop.api.base.BaseApiTest;
import com.toolshop.api.models.request.ItemRequest;
import com.toolshop.api.models.response.cart.CartResponse;
import com.toolshop.api.models.response.product.PaginatedProductResponse;
import com.toolshop.api.services.Cart;
import com.toolshop.api.services.Product;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.testdata.ApiExcelTestCases;
import com.toolshop.utilities.testdata.ApiTestCaseRow;
import com.toolshop.utilities.testdata.ApiTestResultRecorder;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@Tag("CartServices")
public class CartServiceTests extends BaseApiTest {

    static Stream<ApiTestCaseRow> createNewCartCases() {return ApiExcelTestCases.forParameterGroup("CART_NEW").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("createNewCartCases")
    @DisplayName("Create a New Cart")
    @Tag("Positive")
    public void createNewCartTest(ApiTestCaseRow tc)
    {
        try{

            Cart cart = new Cart();
            Response response = cart.createCart();
            String cartId = response.jsonPath().getString("id");

            ApiTestResultRecorder.verifyStatus(tc, response);   // records, then asserts
            assertAll("new cart id",
                    () -> assertNotNull(cartId, "id should be present in the response"),
                    () -> assertFalse(cartId.isBlank(), "id should not be blank")
            );

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> addProductsToCartPosCases() {return ApiExcelTestCases.forParameterGroup("CART_ADD_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("addProductsToCartPosCases")
    @DisplayName("Add Products to Cart")
    @Tag("Positive")
    void addProductsToCartPositiveTest(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();
            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response response = product.getProducts();
            PaginatedProductResponse products = response.jsonPath().getObject(".", PaginatedProductResponse.class);
            String productId = (products.getData()).getFirst().getId();

            String payload = ApiExcelTestCases.resolve(tc.requestBody()).replace("<productId>", productId);

            Response addProductResponse = cart.addItemToCart(cartId,payload);

            ApiTestResultRecorder.verifyStatus(tc, addProductResponse);   // records, then asserts

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> addProductsToCartNegCases() {return ApiExcelTestCases.forParameterGroup("CART_ADD_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("addProductsToCartNegCases")
    @DisplayName("Add Products to Cart")
    @Tag("Negative")
    void addProductsToCartNegativeTest(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();
            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response response = product.getProducts();
            PaginatedProductResponse products = response.jsonPath().getObject(".", PaginatedProductResponse.class);
            String productId = (products.getData()).getFirst().getId();

            String payload = ApiExcelTestCases.resolve(tc.requestBody()).replace("<productId>", productId);

            Response addProductResponse = cart.addItemToCart(cartId,payload);

            ApiTestResultRecorder.verifyStatus(tc, addProductResponse);   // records, then asserts

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }


    static Stream<ApiTestCaseRow> getCartDetailsPositiveCases() {return ApiExcelTestCases.forParameterGroup("CART_DETAIL_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getCartDetailsPositiveCases")
    @DisplayName("View Cart Details by a valid ID")
    @Tag("Positive")
    void getCartDetailsPositiveTest(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();

            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response response = product.getProducts();
            PaginatedProductResponse products = response.jsonPath().getObject(".", PaginatedProductResponse.class);
            String productId = (products.getData()).getFirst().getId();

            Response addProductResponse = cart.addItemToCart(cartId,new ItemRequest(productId,3));
            Response getCartResponse = cart.getCart(cartId);

            ApiTestResultRecorder.verifyStatus(tc, addProductResponse);   // records, then asserts
            assertAll("Cart Details",
                    () -> assertNotNull(getCartResponse.body().toString(), "Cart details should be present in the response"),
                    () ->  assertThat(getCartResponse.getBody().asString(),
                            matchesJsonSchemaInClasspath("schemas/cart/cart-response.schema.json"))
            );

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> getCartDetailsNegativeCases() {return ApiExcelTestCases.forParameterGroup("CART_DETAIL_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getCartDetailsNegativeCases")
    @DisplayName("View Cart Details by an invalid ID")
    @Tag("Negative")
    void getCartDetailsNegativeTest(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            String pathParam = ApiExcelTestCases.resolve(tc.requestParameter());
            Response getCartResponse = cart.getCart(pathParam);

            ApiTestResultRecorder.verifyStatus(tc, getCartResponse);   // records, then asserts

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> updateProductQuantityPosCases() {return ApiExcelTestCases.forParameterGroup("CART_UPDATE_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("updateProductQuantityPosCases")
    @DisplayName("Update Quantity of an existing Product")
    @Tag("Positive")
    void updateProductQuantityPositiveTest(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();

            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response response = product.getProducts();
            PaginatedProductResponse products = response.jsonPath().getObject(".", PaginatedProductResponse.class);
            String productId = (products.getData()).getFirst().getId();

            Response addProductResponse = cart.addItemToCart( cartId, new ItemRequest(productId,1) );
            Response updatedCartResponse = cart.updateItemQuantity(cartId, new ItemRequest(productId,3));
            int productQuantity =(cart.getCart(cartId).jsonPath().getObject(".", CartResponse.class)).getCartItems().getFirst().getQuantity();

            ApiTestResultRecorder.verifyStatus(tc, updatedCartResponse);   // records, then asserts
            assertEquals(3,productQuantity);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> updateProductQuantityNegCases() {return ApiExcelTestCases.forParameterGroup("CART_UPDATE_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("updateProductQuantityNegCases")
    @DisplayName("Update Quantity of a non-existing Product")
    @Tag("Negative")
    void updateProductQuantityNegativeTest(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();
            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response response = product.getProducts();
            PaginatedProductResponse products = response.jsonPath().getObject(".", PaginatedProductResponse.class);
            String productId = (products.getData()).getFirst().getId();

            String payload = ApiExcelTestCases.resolve(tc.requestBody());

            Response updatedCartResponse = cart.updateItemQuantity(cartId, payload);

            ApiTestResultRecorder.verifyStatus(tc, updatedCartResponse);   // records, then asserts

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> deleteProductCases() {return ApiExcelTestCases.forParameterGroup("CART_PROD_DELETE").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("deleteProductCases")
    @DisplayName("Remove Product from Cart")
    @Tag("Positive")
    void deleteProductTest(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();
            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response response = product.getProducts();
            PaginatedProductResponse products = response.jsonPath().getObject(".", PaginatedProductResponse.class);
            String productId = (products.getData()).getFirst().getId();

            Response addProductResponse = cart.addItemToCart( cartId, new ItemRequest(productId,1) );

            Response updatedCartResponse = cart.deleteProductFromCart(cartId, productId);

            ApiTestResultRecorder.verifyStatus(tc, updatedCartResponse);   // records, then asserts

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> deleteCartCases() {return ApiExcelTestCases.forParameterGroup("CART_DELETE").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("deleteCartCases")
    @DisplayName("Remove Product from Cart")
    @Tag("Positive")
    void deleteCartTest(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();
            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response updatedCartResponse = cart.deleteCart(cartId);

            ApiTestResultRecorder.verifyStatus(tc, updatedCartResponse);   // records, then asserts
            assertEquals(404, cart.getCart(cartId).getStatusCode());

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }







}