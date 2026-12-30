package com.toolshop.ui.tests;

import com.toolshop.ui.base.BaseUiTest;
import com.toolshop.ui.pages.Cart.CartBillingPage;
import com.toolshop.ui.pages.Cart.CartPaymentPage;
import com.toolshop.ui.pages.Cart.CartSignInPage;
import com.toolshop.ui.pages.ProductPage;
import com.toolshop.utilities.testdata.UiExcelTestCases;
import com.toolshop.utilities.testdata.UiTestCaseRow;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

import static java.util.Map.entry;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Data-driven UI tests for the cart and checkout flow.
 * <p>
 * Each test starts on the Home page, adds one or two products to the cart, and then runs
 * one step of checkout: quantity changes, deletions, totals, sign-in (registered or guest),
 * billing, or payment. Test data comes from Excel rows of the form
 * {@code key:value;key:value}. Each key is mapped to a page setter through one of the
 * {@code *_SETTERS} maps. Each test writes PASSED or FAILED back to its Excel row.
 * <p>
 * Test groups:
 * <ul>
 *   <li>{@code CART_POS}, {@code CART_DEL_POS}, {@code CART_TOTAL_POS}, {@code CART_EMPTY_POS}:
 *       cart page behavior.</li>
 *   <li>{@code CART_LOG_POS}, {@code CART_LOG_NEG_I}: registered-user sign-in in checkout.</li>
 *   <li>{@code CART_GUEST_POS}, {@code CART_GUEST_NEG}: guest sign-in in checkout.</li>
 *   <li>{@code CART_BILL_POS}, {@code CART_BILL_NEG}: billing address step.</li>
 *   <li>{@code CART_PAY_POS}, {@code CART_PAY_NEG}: payment step.</li>
 * </ul>
 * Each test is independent: it starts a new browser and adds its own products.
 */
@Tag("Cart")
public class CartTests extends BaseUiTest {

    /**
     * Maps Excel keys to {@link CartSignInPage} setters for the registered-user login form.
     */
    private static final Map<String, BiConsumer<CartSignInPage, String>> SETTERS = Map.ofEntries(
            entry("password", CartSignInPage::setPassword),
            entry("email", CartSignInPage::setEmail)
    );

    /**
     * Maps Excel keys to {@link CartSignInPage} setters for the guest form.
     */
    private static final Map<String, BiConsumer<CartSignInPage, String>> GUEST_SETTERS = Map.ofEntries(
            entry("first_name", CartSignInPage::setGuestFirstName),
            entry("last_name", CartSignInPage::setGuestLastName),
            entry("email", CartSignInPage::setGuestEmail)
    );

    /**
     * Maps Excel keys to {@link CartBillingPage} setters for the billing form.
     * Applied with {@link #applySetters}, so keys not in this map are ignored.
     */
    private static final Map<String, BiConsumer<CartBillingPage, String>> BILLING_SETTERS = Map.ofEntries(
            entry("country", CartBillingPage::setCountry),
            entry("postal_code", CartBillingPage::setPostalCode),
            entry("house_number", CartBillingPage::setHouseNumber)
    );

    /**
     * Maps Excel keys to {@link CartPaymentPage} setters for the payment form.
     * <p>
     * This is a {@link LinkedHashMap}, so setters run in the order listed here. The gift card
     * fields only appear after {@code payment_method} is set to "Gift Card", so that key must
     * come first.
     */
    private static final Map<String, BiConsumer<CartPaymentPage, String>> PAY_SETTERS = new LinkedHashMap<>();

    static {
        PAY_SETTERS.put("payment_method", CartPaymentPage::setPaymentMethod);
        PAY_SETTERS.put("monthly_installments", CartPaymentPage::setMonthlyInstallments);
        PAY_SETTERS.put("gift_card_number", CartPaymentPage::setGiftCardNumber);
        PAY_SETTERS.put("gift_card_validation_code", CartPaymentPage::setGiftCardValidationCode);
    }

    /**
     * Splits a test-data cell into key/value pairs.
     * <p>
     * Pairs are separated by {@code ;}. Each pair is split at the first {@code :}, and both
     * parts are trimmed. Blank pairs and pairs without a colon are skipped. An empty value
     * such as {@code country:} is kept as an empty string.
     *
     * @param raw the raw cell text, for example {@code "first_name:John;country:"}
     * @return the pairs in their original order
     */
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

    /**
     * Applies the values that match a setter map to one page, in the map's iteration order.
     * <p>
     * Keys in {@code setters} that are missing from {@code values} are skipped. Keys in
     * {@code values} that are not in {@code setters} are ignored, so the same values map can
     * be applied to several pages in turn.
     *
     * @param <P> the page type the setters belong to
     * @param page the page object to fill
     * @param setters the setters for this page, keyed by Excel key
     * @param values the parsed row data
     */
    //For tests that use multiple setters
    private static <P> void applySetters(P page, Map<String, BiConsumer<P, String>> setters, Map<String, String> values) {
        setters.forEach((key, setter) -> {
            if (values.containsKey(key)) {
                setter.accept(page, values.get(key));
            }
        });
    }

    //--------------------------Test Methods------------------------------------

    /**
     * Supplies the rows for {@link #cartPositiveCart(UiTestCaseRow)} from the {@code CART_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_POS").stream();
    }

    /**
     * Adds a product to the cart, changes its quantity, and asserts the update message.
     * <p>
     * The cell must contain {@code quantity:N}. The test asserts that the cart alert reads
     * {@code "Product quantity updated."}. It does not check the new quantity or the total.
     * The product's price is read but not used.
     *
     * @param tc the Excel row to run
     */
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

        product1Page.clickAddToCartBtn();
        product1Page.clickAlert();

        var cartPage = product1Page.goToCartPage();
        cartPage.setProductQuantity(productName,quantity);

        assertEquals("Product quantity updated.",cartPage.getAlertText());

    }

    /**
     * Supplies the rows for {@link #CartDeletePositiveCart(UiTestCaseRow)} from the
     * {@code CART_DEL_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartDeletePositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_DEL_POS").stream();
    }

    /**
     * Adds two products, deletes the second one from the cart, and checks the result.
     * <p>
     * The test asserts that the cart alert reads {@code "Product deleted."} and that the drop
     * in total equals the unit price of the <b>first</b> product. Because the second product
     * is the one deleted, that comparison only holds when both products cost the same. The
     * total is compared as a {@code double} with no tolerance.
     *
     * @param tc the Excel row to run; the row's data is not used
     */
    @ParameterizedTest
    @MethodSource("CartDeletePositiveCases")
    @DisplayName("Checkout Process: Delete one Product and check Total Price")
    @Tag("Positive")
    public void CartDeletePositiveCart(UiTestCaseRow tc) {

        var product1Page = homePage.goToProduct1Page();
        String price = product1Page.getUnitPriceText();

        product1Page.clickAddToCartBtn();
        product1Page.clickAlert();
        product1Page.clickHomeBtn();

        ProductPage product2Page = homePage.goToProduct2Page();
        String product2Name = product2Page.getProductName();
        product2Page.clickAddToCartBtn();
        product2Page.clickAlert();

        var cartPage = product1Page.goToCartPage();
        String beforeTotal = cartPage.getTotalPrice().replace("$","");
        cartPage.clickDeleteProduct(product2Name);

        String afterTotal = cartPage.getTotalPrice().replace("$","");
        assertAll(
                () -> assertEquals("Product deleted.",cartPage.getAlertText()),
                () -> assertEquals((Double.parseDouble(beforeTotal) - Double.parseDouble(afterTotal)), Double.parseDouble(price),0.001)
        );
    }

    /**
     * Supplies the rows for {@link #CartTotalPositiveCart(UiTestCaseRow)} from the
     * {@code CART_TOTAL_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartTotalPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_TOTAL_POS").stream();
    }

    /**
     * Adds two products and asserts that the cart total equals the sum of their unit prices.
     * <p>
     * The total is compared as a {@code double} with no tolerance, so rounding can cause
     * false failures. The {@code $} sign is stripped before parsing.
     *
     * @param tc the Excel row to run; the row's data is not used
     */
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

        assertEquals((Double.parseDouble(product1Price) + Double.parseDouble(product2Price)), Double.parseDouble(total),0.001);
    }

    /**
     * Supplies the rows for {@link #EmptyCartPositiveTests(UiTestCaseRow)} from the
     * {@code CART_EMPTY_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> EmptyCartPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_EMPTY_POS").stream();
    }

    /**
     * Adds two products, deletes both from the cart, and asserts the empty-cart message.
     * <p>
     * The second product's name is read through {@code product1Page}. That object still
     * points at the same browser, so the read returns the product 2 heading that is on screen.
     * It works, but it is misleading.
     *
     * @param tc the Excel row to run; the row's data is not used
     */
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

    /**
     * Supplies the rows for {@link #cartSignInPositiveTests(UiTestCaseRow)} from the
     * {@code CART_LOG_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartSignInPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_LOG_POS").stream();
    }

    /**
     * Signs in as a registered user from checkout and asserts that the billing page loads.
     * <p>
     * The cell must contain {@code email:...} and {@code password:...}. The test does not wait
     * for the login result before clicking Proceed. The billing page check is the only
     * assertion.
     *
     * @param tc the Excel row to run
     */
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

            assertTrue(cartBillingPage.isPageLoaded());

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }


    /**
     * Supplies the rows for {@link #cartSignInNegativeTests(UiTestCaseRow)} from the
     * {@code CART_LOG_NEG_I} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartSignInNegativeCases() {
        return UiExcelTestCases.forParameterGroup("CART_LOG_NEG_I").stream();
    }

    /**
     * Signs in as a registered user with invalid credentials and asserts rejection.
     * <p>
     * Passes only if the Proceed button is not displayed and at least one validation error
     * is visible. The test waits up to 2 seconds for an outcome first.
     *
     * @param tc the Excel row to run
     */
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

    /**
     * Supplies the rows for {@link #cartGuestSignInPositiveTests(UiTestCaseRow)} from the
     * {@code CART_GUEST_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartGuestSignInPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_GUEST_POS").stream();
    }

    /**
     * Continues as a guest from checkout and asserts that the billing section loads.
     * <p>
     * Uses {@link #GUEST_SETTERS} directly, so a key outside that map throws a
     * {@link NullPointerException}.
     *
     * @param tc the Excel row to run
     */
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


    /**
     * Supplies the rows for {@link #cartGuestSignInNegativeTests(UiTestCaseRow)} from the
     * {@code CART_GUEST_NEG} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartGuestSignInNegativeCases() {
        return UiExcelTestCases.forParameterGroup("CART_GUEST_NEG").stream();
    }

    /**
     * Continues as a guest with invalid details and asserts that validation errors appear.
     * <p>
     * Passes only if at least one validation error is visible after submit. The error list is
     * printed to standard output as a debugging aid.
     *
     * @param tc the Excel row to run
     */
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
            var cartSignInPage = cartPage.clickCheckoutBtn();
            cartSignInPage.clickContinueAsGuestTab();

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            values.forEach((name, value) -> GUEST_SETTERS.get(name).accept(cartSignInPage, value));
            cartSignInPage.clickGuestSubmitBtn();
            cartSignInPage.waitForOutcome();

            List<String> errors = cartSignInPage.getVisibleErrors();
            assertFalse(errors.isEmpty(),
                    "Expected at least one validation error but none were shown");


            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }

    //----------------------------------------------------------------------------------------

    /**
     * Supplies the rows for {@link #cartBillingPositiveTests(UiTestCaseRow)} from the
     * {@code CART_BILL_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartBillingPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_BILL_POS").stream();
    }

    /**
     * Fills the guest and billing forms with valid data and asserts that payment loads.
     * <p>
     * Guest fields come from {@link #GUEST_SETTERS} and billing fields from
     * {@link #BILLING_SETTERS}, both through {@link #applySetters}. The test asserts that the
     * billing section loads, that no validation errors are shown after Proceed, and that the
     * payment section loads.
     *
     * @param tc the Excel row to run
     */
    @ParameterizedTest
    @MethodSource("CartBillingPositiveCases")
    @DisplayName("Checkout Process: Fill in the Billing Form with valid Data")
    @Tag("Positive")
    public void cartBillingPositiveTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            var product1Page = homePage.goToProduct1Page();
            product1Page.clickAddToCartBtn();
            product1Page.clickAlert();
            var cartPage = product1Page.goToCartPage();
            var cartSignInPage =  cartPage.clickCheckoutBtn();
            cartSignInPage.clickContinueAsGuestTab();

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            applySetters(cartSignInPage, GUEST_SETTERS, values);

            cartSignInPage.clickGuestSubmitBtn();
            CartBillingPage cartBillingPage = cartSignInPage.clickGuestProceedBtn();

            assertTrue(cartBillingPage.isSectionLoaded(),"Billing Page Failed to load");
            //Billing Page
            applySetters(cartBillingPage, BILLING_SETTERS, values);
            CartPaymentPage cartPaymentPage = cartBillingPage.clickProceedBtn();
            cartBillingPage.waitForOutcome();
            List<String> errors = cartBillingPage.getVisibleErrors();

            assertTrue(errors.isEmpty(),"Expected No error but found: "+errors);
            assertTrue(cartPaymentPage.isSectionLoaded(),"Payment Page Failed to load");


            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }


    /**
     * Supplies the rows for {@link #cartBillingNegativeTests(UiTestCaseRow)} from the
     * {@code CART_BILL_NEG} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartBillingNegativeCases() {
        return UiExcelTestCases.forParameterGroup("CART_BILL_NEG").stream();
    }

    /**
     * Fills the billing form with invalid data and asserts that Proceed stays disabled.
     * <p>
     * The check that validation errors appear is commented out in the code, so the test only
     * confirms that the Proceed button is disabled. It passes for any reason the button is
     * disabled, not only for the validation error the row was meant to trigger.
     *
     * @param tc the Excel row to run
     */
    @ParameterizedTest
    @MethodSource("CartBillingNegativeCases")
    @DisplayName("Checkout Process: Fill in the Billing Form with invalid Data")
    @Tag("Negative")
    public void cartBillingNegativeTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            var product1Page = homePage.goToProduct1Page();
            product1Page.clickAddToCartBtn();
            product1Page.clickAlert();
            var cartPage = product1Page.goToCartPage();
            var cartSignInPage =  cartPage.clickCheckoutBtn();
            cartSignInPage.clickContinueAsGuestTab();

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            applySetters(cartSignInPage, GUEST_SETTERS, values);

            cartSignInPage.clickGuestSubmitBtn();
            CartBillingPage cartBillingPage = cartSignInPage.clickGuestProceedBtn();

            assertTrue(cartBillingPage.isSectionLoaded(),"Billing Page Failed to load");
            //Billing Page
            applySetters(cartBillingPage, BILLING_SETTERS, values);

            assertAll(
                    ()-> assertFalse(cartBillingPage.isBtnEnabled(),"Checkout Process proceed regardless of found errors")
            );

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }


//----------------------------------------------------------------------------------------

    /**
     * Supplies the rows for {@link #cartPaymentPositiveTests(UiTestCaseRow)} from the
     * {@code CART_PAY_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartPaymentPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CART_PAY_POS").stream();
    }

    /**
     * Completes checkout with valid guest, billing, and payment data and asserts the order is
     * confirmed.
     * <p>
     * Payment fields are set from {@link #PAY_SETTERS} in map order, so the payment method
     * is selected before the gift card fields. The Finish button is then clicked. The code
     * currently clicks it twice, which may submit the order twice or fail on the second click.
     *
     * @param tc the Excel row to run
     */
    @ParameterizedTest
    @MethodSource("CartPaymentPositiveCases")
    @DisplayName("Checkout Process: Fill in the Payment Form with valid Data")
    @Tag("Positive")
    public void cartPaymentPositiveTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            var product1Page = homePage.goToProduct1Page();
            product1Page.clickAddToCartBtn();
            product1Page.clickAlert();
            var cartPage = product1Page.goToCartPage();
            var cartSignInPage =  cartPage.clickCheckoutBtn();
            cartSignInPage.clickContinueAsGuestTab();

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            applySetters(cartSignInPage, GUEST_SETTERS, values);

            cartSignInPage.clickGuestSubmitBtn();
            CartBillingPage cartBillingPage = cartSignInPage.clickGuestProceedBtn();

            assertTrue(cartBillingPage.isSectionLoaded(),"Billing Page Failed to load");
            //Billing Page
            applySetters(cartBillingPage, BILLING_SETTERS, values);
            CartPaymentPage cartPaymentPage = cartBillingPage.clickProceedBtn();
            //Payment Page
            applySetters(cartPaymentPage, PAY_SETTERS, values);
            cartPaymentPage.clickCheckoutButton();
            cartPaymentPage.clickCheckoutButton();

            assertTrue(cartPaymentPage.isOrderConfirmed(),"Failed to confirm order");


            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }


    /**
     * Supplies the rows for {@link #cartPaymentNegativeTests(UiTestCaseRow)} from the
     * {@code CART_PAY_NEG} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> CartPaymentNegativeCases() {
        return UiExcelTestCases.forParameterGroup("CART_PAY_NEG").stream();
    }

    /**
     * Fills the payment form with invalid data and asserts that Finish cannot be used.
     * <p>
     * If Finish is enabled after the fields are set, the code clicks it, and then asserts that
     * it is disabled. Clicking Finish can place an order, so this path can change application
     * state. The assertion only checks the button's state afterward.
     *
     * @param tc the Excel row to run
     */
    @ParameterizedTest
    @MethodSource("CartPaymentNegativeCases")
    @DisplayName("Checkout Process: Fill in the Payment Form with invalid Data")
    @Tag("Negative")
    public void cartPaymentNegativeTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            var product1Page = homePage.goToProduct1Page();
            product1Page.clickAddToCartBtn();
            product1Page.clickAlert();
            var cartPage = product1Page.goToCartPage();
            var cartSignInPage =  cartPage.clickCheckoutBtn();
            cartSignInPage.clickContinueAsGuestTab();

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            applySetters(cartSignInPage, GUEST_SETTERS, values);

            cartSignInPage.clickGuestSubmitBtn();
            CartBillingPage cartBillingPage = cartSignInPage.clickGuestProceedBtn();

            assertTrue(cartBillingPage.isSectionLoaded(),"Billing Page Failed to load");
            //Billing Page
            applySetters(cartBillingPage, BILLING_SETTERS, values);
            CartPaymentPage cartPaymentPage = cartBillingPage.clickProceedBtn();
            //Payment Page
            applySetters(cartPaymentPage, PAY_SETTERS, values);
            if (cartPaymentPage.isCheckoutBtnEnabled())
                cartPaymentPage.clickCheckoutButton();

            assertFalse(cartPaymentPage.isCheckoutBtnEnabled(),"Payment Process proceeded regardless of errors");

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }

}