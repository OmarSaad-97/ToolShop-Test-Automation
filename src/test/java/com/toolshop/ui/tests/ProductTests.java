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


public class ProductTests extends BaseUiTest {

    static @NonNull Stream<UiTestCaseRow> productPositiveCases() {
        return UiExcelTestCases.forParameterGroup("QTY_POS").stream();
    }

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

            System.out.println(productPage.getCartAlertText());
            assertEquals("Product added to shopping cart.",productPage.getCartAlertText(),"Product was not successfully added to shopping cart.");


            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }



static @NonNull Stream<UiTestCaseRow> productNegativeCases() {
    return UiExcelTestCases.forParameterGroup("QTY_NEG").stream();
}

@ParameterizedTest
@MethodSource("productNegativeCases")
@DisplayName("Input a valid Product Quantity")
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


