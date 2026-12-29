package com.toolshop.ui.tests;

import com.toolshop.ui.base.BaseUiTest;
import com.toolshop.ui.pages.Cart.CartBillingPage;
import com.toolshop.ui.pages.Cart.CartSignInPage;
import com.toolshop.ui.pages.ProductPage;
import com.toolshop.ui.pages.RegistrationPage;
import com.toolshop.utilities.testdata.UiExcelTestCases;
import com.toolshop.utilities.testdata.UiTestCaseRow;
import org.apache.poi.hpsf.Decimal;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

import static java.util.Map.entry;
import static org.junit.jupiter.api.Assertions.*;

@Tag("Cart")
public class CartTests extends BaseUiTest {

    private static final Map<String, BiConsumer<CartSignInPage, String>> SETTERS = Map.ofEntries(
            entry("password", CartSignInPage::setPassword),
            entry("email", CartSignInPage::setEmail)
    );

    private static final Map<String, BiConsumer<CartSignInPage, String>> GUEST_SETTERS = Map.ofEntries(
            entry("first_name", CartSignInPage::setGuestFirstName),
            entry("last_name", CartSignInPage::setGuestLastName),
            entry("email", CartSignInPage::setGuestEmail)
    );

    private static Map<String, String> parseTestData(String raw) {
        Map<String, String> data = new LinkedHashMap<>();
        for (String pair : raw.split(";")) {
            if (pair.isBlank()) continue;
            String[] kv = pair.split(":", 2);
            if (kv.length == 2) {
                data.put(kv[0].trim(), kv[1].trim());
            }
        }
        return data;
    }



    static @NonNull Stream<UiTestCaseRow> CartPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_POS").stream();
    }

    @ParameterizedTest
    @MethodSource("CartPositiveCases")
    @DisplayName("Checkout Process: Change a Product quantity")
    @Tag("Positive")
    public void cartPositiveCart(UiTestCaseRow tc) {

        String value = UiExcelTestCases.resolve(tc.testData());
        String[] parts = value.split(":",2);
        String quantity = parts[1];

        var product1Page = homePage.goToProduct1Page();
        String productName = product1Page.getProductName();
        String price = product1Page.getUnitPriceText();

        product1Page.clickAddToCartBtn();
        product1Page.clickAlert();

        var cartPage = product1Page.goToCartPage();
        cartPage.setProductQuantity(productName,quantity);

        assertEquals("Product quantity updated.",cartPage.getAlertText());

    }

    static @NonNull Stream<UiTestCaseRow> CartDeletePositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_DEL_POS").stream();
    }

    @ParameterizedTest
    @MethodSource("CartDeletePositiveCases")
    @DisplayName("Checkout Process: Change a Product quantity")
    @Tag("Positive")
    public void CartDeletePositiveCart(UiTestCaseRow tc) {

        var product1Page = homePage.goToProduct1Page();
        String productName = product1Page.getProductName();
        String price = product1Page.getUnitPriceText();

        product1Page.clickAddToCartBtn();
        product1Page.clickAlert();
        product1Page.clickHomeBtn();

        ProductPage product2Page = homePage.goToProduct2Page();
        String product2Name = product1Page.getProductName();
        product2Page.clickAddToCartBtn();
        product2Page.clickAlert();

        var cartPage = product1Page.goToCartPage();
        String beforeTotal = cartPage.getTotalPrice().replace("$","");
        cartPage.clickDeleteProduct(product2Name);
        //product2Page.clickAlert();
        String afterTotal = cartPage.getTotalPrice().replace("$","");
        assertAll(
                () -> assertEquals("Product deleted.",cartPage.getAlertText()),
                () -> assertEquals((Double.parseDouble(beforeTotal) - Double.parseDouble(afterTotal)), Double.parseDouble(price))
        );
    }

    static @NonNull Stream<UiTestCaseRow> CartTotalPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_TOTAL_POS").stream();
    }

    @ParameterizedTest
    @MethodSource("CartTotalPositiveCases")
    @DisplayName("Checkout Process: Verify the cart's total")
    @Tag("Positive")
    public void CartTotalPositiveCart(UiTestCaseRow tc) {

        var product1Page = homePage.goToProduct1Page();
        String product1Price = product1Page.getUnitPriceText();

        product1Page.clickAddToCartBtn();
        product1Page.clickAlert();
        product1Page.clickHomeBtn();

        ProductPage product2Page = homePage.goToProduct2Page();
        String product2Price = product2Page.getUnitPriceText();
        product2Page.clickAddToCartBtn();
        product2Page.clickAlert();

        var cartPage = product2Page.goToCartPage();
        String total = cartPage.getTotalPrice().replace("$","");

        assertEquals((Double.parseDouble(product1Price) + Double.parseDouble(product2Price)), Double.parseDouble(total));
    }

    static @NonNull Stream<UiTestCaseRow> EmptyCartPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_EMPTY_POS").stream();
    }

    @ParameterizedTest
    @MethodSource("EmptyCartPositiveCases")
    @DisplayName("Checkout Process:A Message appear on Empty Cart")
    @Tag("Positive")
    public void EmptyCartPositiveTests(UiTestCaseRow tc) {

        var product1Page = homePage.goToProduct1Page();
        String product1Name = product1Page.getProductName();

        product1Page.clickAddToCartBtn();
        product1Page.clickAlert();
        product1Page.clickHomeBtn();

        ProductPage product2Page = homePage.goToProduct2Page();
        String product2Name = product1Page.getProductName();
        product2Page.clickAddToCartBtn();
        product2Page.clickAlert();

        var cartPage = product2Page.goToCartPage();
        cartPage.clickDeleteProduct(product1Name);
        cartPage.clickAlert();
        cartPage.clickDeleteProduct(product2Name);
        cartPage.clickAlert();

        assertEquals("The cart is empty. Nothing to display.",cartPage.getEmptyCartMessage(),"Cart is not empty.");
    }

    static @NonNull Stream<UiTestCaseRow> CartSignInPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_LOG_POS").stream();
    }

    @ParameterizedTest
    @MethodSource("CartSignInPositiveCases")
    @DisplayName("Checkout Process: Sign in with a valid credentials")
    @Tag("Positive")
    public void cartSignInPositiveTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            var product1Page = homePage.goToProduct1Page();
            product1Page.clickAddToCartBtn();
            product1Page.clickAlert();
            var cartPage = product1Page.goToCartPage();
            var cartSignInPage =  cartPage.clickCheckoutBtn();

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            values.forEach((name, value) -> SETTERS.get(name).accept(cartSignInPage, value));
            cartSignInPage.clickLoginBtn();
            CartBillingPage cartBillingPage = cartSignInPage.clickProceedBtn();

            assertTrue(cartBillingPage.isLoaded());

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

}


    static @NonNull Stream<UiTestCaseRow> CartSignInNegativeCases() {
        return UiExcelTestCases.forParameterGroup("CART_LOG_NEG").stream();
    }

    @ParameterizedTest
    @MethodSource("CartSignInNegativeCases")
    @DisplayName("Checkout Process: Sign in with invalid credentials")
    @Tag("Negative")
    public void cartSignInNegativeTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            var product1Page = homePage.goToProduct1Page();
            product1Page.clickAddToCartBtn();
            product1Page.clickAlert();
            var cartPage = product1Page.goToCartPage();
            var cartSignInPage =  cartPage.clickCheckoutBtn();

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            values.forEach((name, value) -> SETTERS.get(name).accept(cartSignInPage, value));
            cartSignInPage.clickLoginBtn();
            cartSignInPage.waitForOutcome();

            List<String> errors = cartSignInPage.getVisibleErrors();

            assertAll(
                    () -> assertFalse(cartSignInPage.isProceedBtnDisplayed(),
                            "Sign in Proceeded for invalid input"),
                    () -> assertFalse(errors.isEmpty(),
                            "Expected at least one validation error but none were shown")
            );

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }

    //----------------------------------------------------------------------------------------

    static @NonNull Stream<UiTestCaseRow> CartGuestSignInPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_GUEST_POS").stream();
    }

    @ParameterizedTest
    @MethodSource("CartGuestSignInPositiveCases")
    @DisplayName("Checkout Process: Sign in with a valid Guest credentials")
    @Tag("Positive")
    public void cartGuestSignInPositiveTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            var product1Page = homePage.goToProduct1Page();
            product1Page.clickAddToCartBtn();
            product1Page.clickAlert();
            var cartPage = product1Page.goToCartPage();
            var cartSignInPage =  cartPage.clickCheckoutBtn();
            cartSignInPage.clickContinueAsGuestTab();

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            values.forEach((name, value) -> GUEST_SETTERS.get(name).accept(cartSignInPage, value));
            cartSignInPage.clickGuestSubmitBtn();
            CartBillingPage cartBillingPage = cartSignInPage.clickGuestProceedBtn();

            assertTrue(cartBillingPage.isSectionLoaded());


            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }


    static @NonNull Stream<UiTestCaseRow> CartGuestSignInNegativeCases() {
        return UiExcelTestCases.forParameterGroup("CART_GUEST_NEG").stream();
    }

    @ParameterizedTest
    @MethodSource("CartGuestSignInNegativeCases")
    @DisplayName("Checkout Process: Sign in with invalid Guest credentials")
    @Tag("Negative")
    public void cartGuestSignInNegativeTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            var product1Page = homePage.goToProduct1Page();
            product1Page.clickAddToCartBtn();
            product1Page.clickAlert();
            var cartPage = product1Page.goToCartPage();
            var cartSignInPage =  cartPage.clickCheckoutBtn();
            cartSignInPage.clickContinueAsGuestTab();

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            values.forEach((name, value) -> GUEST_SETTERS.get(name).accept(cartSignInPage, value));
            cartSignInPage.clickGuestSubmitBtn();
            cartSignInPage.waitForOutcome();

            List<String> errors = cartSignInPage.getVisibleErrors();
            System.out.println(errors);
            assertFalse(errors.isEmpty(),
                            "Expected at least one validation error but none were shown");


            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }





}