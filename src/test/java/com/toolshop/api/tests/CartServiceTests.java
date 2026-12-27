package com.toolshop.api.tests;

import com.toolshop.api.base.BaseTest;
import com.toolshop.api.models.request.ItemRequest;
import com.toolshop.api.models.response.cart.CartItem;
import com.toolshop.api.models.response.cart.CartResponse;
import com.toolshop.api.models.response.product.PaginatedProductResponse;
import com.toolshop.api.models.response.product.ProductResponse;
import com.toolshop.api.services.Cart;
import com.toolshop.api.services.Product;
import com.toolshop.utilities.testdata.ExcelTestCases;
import com.toolshop.utilities.testdata.TestCaseRow;
import com.toolshop.utilities.testdata.TestResultRecorder;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Map;
import java.util.stream.Stream;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@Tag("CartServices")
public class CartServiceTests extends BaseTest {

    static Stream<TestCaseRow> createNewCartCases() {return ExcelTestCases.forParameterGroup("CART_NEW").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("createNewCartCases")
    @DisplayName("Create a New Cart")
    @Tag("Positive")
    public void createNewCartTest(TestCaseRow tc)
    {
        try{

            Cart cart = new Cart();
            Response response = cart.createCart();
            String cartId = response.jsonPath().getString("id");

            TestResultRecorder.verifyStatus(tc, response);   // records, then asserts
            assertAll("new cart id",
                    () -> assertNotNull(cartId, "id should be present in the response"),
                    () -> assertFalse(cartId.isBlank(), "id should not be blank")
            );

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> addProductsToCartPosCases() {return ExcelTestCases.forParameterGroup("CART_ADD_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("addProductsToCartPosCases")
    @DisplayName("Add Products to Cart")
    @Tag("Positive")
    void addProductsToCartPositiveTest(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();
            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response response = product.getProducts();
            PaginatedProductResponse products = response.jsonPath().getObject(".", PaginatedProductResponse.class);
            String productId = (products.getData()).getFirst().getId();

            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<productId>", productId);

            Response addProductResponse = cart.addItemToCart(cartId,payload);

            TestResultRecorder.verifyStatus(tc, addProductResponse);   // records, then asserts

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> addProductsToCartNegCases() {return ExcelTestCases.forParameterGroup("CART_ADD_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("addProductsToCartNegCases")
    @DisplayName("Add Products to Cart")
    @Tag("Negative")
    void addProductsToCartNegativeTest(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();
            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response response = product.getProducts();
            PaginatedProductResponse products = response.jsonPath().getObject(".", PaginatedProductResponse.class);
            String productId = (products.getData()).getFirst().getId();

            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<productId>", productId);

            Response addProductResponse = cart.addItemToCart(cartId,payload);

            TestResultRecorder.verifyStatus(tc, addProductResponse);   // records, then asserts

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }


    static Stream<TestCaseRow> getCartDetailsPositiveCases() {return ExcelTestCases.forParameterGroup("CART_DETAIL_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getCartDetailsPositiveCases")
    @DisplayName("View Cart Details by a valid ID")
    @Tag("Positive")
    void getCartDetailsPositiveTest(TestCaseRow tc)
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

            TestResultRecorder.verifyStatus(tc, addProductResponse);   // records, then asserts
            assertAll("Cart Details",
                    () -> assertNotNull(getCartResponse.body().toString(), "Cart details should be present in the response"),
                    () ->  assertThat(getCartResponse.getBody().asString(),
                            matchesJsonSchemaInClasspath("schemas/cart/cart-response.schema.json"))
            );

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> getCartDetailsNegativeCases() {return ExcelTestCases.forParameterGroup("CART_DETAIL_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("getCartDetailsNegativeCases")
    @DisplayName("View Cart Details by an invalid ID")
    @Tag("Negative")
    void getCartDetailsNegativeTest(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            String pathParam = ExcelTestCases.resolve(tc.requestParameter());
            Response getCartResponse = cart.getCart(pathParam);

            TestResultRecorder.verifyStatus(tc, getCartResponse);   // records, then asserts

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> updateProductQuantityPosCases() {return ExcelTestCases.forParameterGroup("CART_UPDATE_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("updateProductQuantityPosCases")
    @DisplayName("Update Quantity of an existing Product")
    @Tag("Positive")
    void updateProductQuantityPositiveTest(TestCaseRow tc)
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

            TestResultRecorder.verifyStatus(tc, updatedCartResponse);   // records, then asserts
            assertEquals(3,productQuantity);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> updateProductQuantityNegCases() {return ExcelTestCases.forParameterGroup("CART_UPDATE_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("updateProductQuantityNegCases")
    @DisplayName("Update Quantity of a non-existing Product")
    @Tag("Negative")
    void updateProductQuantityNegativeTest(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();
            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response response = product.getProducts();
            PaginatedProductResponse products = response.jsonPath().getObject(".", PaginatedProductResponse.class);
            String productId = (products.getData()).getFirst().getId();

            String payload = ExcelTestCases.resolve(tc.requestBody());

            Response updatedCartResponse = cart.updateItemQuantity(cartId, payload);

            TestResultRecorder.verifyStatus(tc, updatedCartResponse);   // records, then asserts

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> deleteProductCases() {return ExcelTestCases.forParameterGroup("CART_PROD_DELETE").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("deleteProductCases")
    @DisplayName("Remove Product from Cart")
    @Tag("Positive")
    void deleteProductTest(TestCaseRow tc)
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

            TestResultRecorder.verifyStatus(tc, updatedCartResponse);   // records, then asserts

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> deleteCartCases() {return ExcelTestCases.forParameterGroup("CART_DELETE").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("deleteCartCases")
    @DisplayName("Remove Product from Cart")
    @Tag("Positive")
    void deleteCartTest(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Product product = new Product();
            Response newCart = cart.createCart();
            String cartId = newCart.jsonPath().getString("id");

            Response updatedCartResponse = cart.deleteCart(cartId);

            TestResultRecorder.verifyStatus(tc, updatedCartResponse);   // records, then asserts
            assertEquals(404, cart.getCart(cartId).getStatusCode());

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }







}