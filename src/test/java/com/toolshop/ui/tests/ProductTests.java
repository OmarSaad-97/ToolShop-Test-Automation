package com.toolshop.ui.tests;

import com.toolshop.ui.base.BaseUiTest;
import com.toolshop.utilities.testdata.UiExcelTestCases;
import com.toolshop.utilities.testdata.UiTestCaseRow;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Data-driven UI tests for the quantity input on the Combination Pliers product page.
 * <p>
 * Each Excel row has the form {@code quantity:N}, for example {@code quantity:3}. The value
 * after the first colon is used as the quantity.
 * <p>
 * Test groups:
 * <ul>
 *   <li>{@code QTY_POS}: valid quantities. Expects the "added to cart" alert.</li>
 *   <li>{@code QTY_NEG}: invalid quantities. Expects the field not to keep the entered value.</li>
 * </ul>
 */
public class ProductTests extends BaseUiTest {

    /**
     * Supplies the rows for the positive quantity test from the {@code QTY_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> productPositiveCases() {
        return UiExcelTestCases.forParameterGroup("QTY_POS").stream();
    }

    /**
     * Sets a valid quantity, adds the product to the cart, and asserts the success alert.
     * <p>
     * The assertion compares the alert text to {@code "Product added to shopping cart."}.
     * The status cell is set to PASSED only if the assertion succeeds.
     *
     * @param tc the Excel row to run; the cell must contain {@code quantity:N}
     */
    @ParameterizedTest
    @MethodSource("productPositiveCases")
    @DisplayName("Input a valid Product Quantity")
    @Tag("Positive")
    public void productPositiveTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            String values = UiExcelTestCases.resolve(tc.testData());
            String[] parts = values.split(":",2);
            String quantity = parts[1];

            var productPage = homePage.goToProduct1Page();
            productPage.setQuantity(quantity);
            productPage.clickAddToCartBtn();

            assertEquals("Product added to shopping cart.",productPage.getCartAlertText(),"Product was not successfully added to shopping cart.");


            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }


    /**
     * Supplies the rows for the negative quantity test from the {@code QTY_NEG} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> productNegativeCases() {
        return UiExcelTestCases.forParameterGroup("QTY_NEG").stream();
    }

    /**
     * Enters an invalid quantity and asserts the field does not keep it.
     * <p>
     * The assertion compares the requested string with the field's {@code value} attribute.
     * It fails only if the field still shows the exact input. It does not check the site's
     * error message, so it can pass for reasons other than validation.
     *
     * @param tc the Excel row to run; the cell must contain {@code quantity:N}
     */
    @ParameterizedTest
    @MethodSource("productNegativeCases")
    @DisplayName("Input invalid Product Quantity")
    @Tag("Negative")
    public void productNegativeTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            String values = UiExcelTestCases.resolve(tc.testData());
            String[] parts = values.split(":",2);
            String quantity = parts[1];

            var productPage = homePage.goToProduct1Page();
            productPage.setQuantity(quantity);

            assertNotEquals(quantity,productPage.getQuantity(),"Product Quantity allows invalid inputs.");

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }
}