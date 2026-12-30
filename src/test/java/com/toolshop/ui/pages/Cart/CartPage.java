package com.toolshop.ui.pages.Cart;

import com.toolshop.ui.base.BasePage;
import com.toolshop.ui.pages.HomePage;
import org.openqa.selenium.By;

import static com.toolshop.utilities.helpers.ActionsUtilities.sendCharSeqKeys;
import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;
import static org.openqa.selenium.Keys.BACK_SPACE;
import static org.openqa.selenium.Keys.ENTER;

/**
 * Page object for the shopping cart page. Reached from the header's cart link or after
 * adding a product.
 * <p>
 * Rows are located by product name. Each row helper builds an XPath from the name and
 * the cell position, so the name must match the page text exactly.
 * <p>
 * This is the base class for the checkout pages ({@link CartSignInPage},
 * {@link CartBillingPage}, {@link CartPaymentPage}).
 */
public class CartPage extends BasePage {

    private static final By continueShoppingBtn = By.xpath("//button[@data-test='continue-shopping']");
    private static final By checkoutBtn = By.xpath("//button[@data-test='proceed-1']");
    private static final By alert = By.xpath("//div[@role='alert']");
    private static final By cartTotal = By.xpath("//td[@data-test='cart-total']");
    private static final By emptyCartMessage = By.xpath("//p[@class='ng-star-inserted']");

    /**
     * Returns the message shown when the cart is empty.
     *
     * @return the message text, for example {@code "The cart is empty. Nothing to display."}
     */
    public String getEmptyCartMessage() {
        scrollToElement(emptyCartMessage);
        return getText(emptyCartMessage);
    }

    /**
     * Returns the cart total as displayed, including the currency symbol.
     *
     * @return the total text, for example {@code "$25.00"}
     */
    public String getTotalPrice() {
        scrollToElement(cartTotal);
        return getText(cartTotal);
    }

    /**
     * Returns the text of the alert, waiting up to 2 seconds for it to appear.
     *
     * @return the alert text
     */
    public String getAlertText() {
        waitUntilVisible(alert,2);
        return getText(alert);
    }

    /**
     * Clicks the alert to dismiss it, waiting up to 2 seconds for it to appear.
     */
    public void clickAlert() {
        waitUntilVisible(alert,2);
        click(alert);
    }

    /**
     * Changes the quantity of a product in the cart.
     * <p>
     * Clears the field with one backspace, types the new quantity, then presses Enter to
     * apply it. The product is found by name, so a name containing an apostrophe or quote
     * breaks the XPath.
     *
     * @param productName the product name as shown in the cart row
     * @param quantity the new quantity to enter
     */
    public void setProductQuantity(String productName, String quantity) {
        By quantityField = By.xpath(
                "//td[@class='col-md-4'][.//span[contains(translate(., NBSP, ' '), '"+ productName +"')]]/following::td[1]/input");

        click(quantityField);
        sendCharSeqKeys(quantityField,BACK_SPACE);
        sendCharSeqKeys(quantityField,quantity);
        sendCharSeqKeys(quantityField,ENTER);
    }

    /**
     * Clicks the delete control on the row for the named product.
     * <p>
     * The delete control is found by its position relative to the name cell, so a change in
     * the column layout breaks this method.
     *
     * @param productName the product name as shown in the cart row
     */
    public void clickDeleteProduct(String productName) {
        By quantityField = By.xpath(
                "//td[@class='col-md-4'][.//span[contains(translate(., NBSP, ' '), '"+ productName +"')]]/following::td[4]/a");
        scrollToElement(quantityField);
        click(quantityField);
    }

    /**
     * Returns the line total for the named product, read from its row.
     *
     * @param productName the product name as shown in the cart row
     * @return the line total text, for example {@code "$12.50"}
     */
    public String getProductTotalPrice(String productName) {
        By priceField = By.xpath(
                "//td[@class='col-md-4'][.//span[contains(translate(., NBSP, ' '), '"+ productName +"')]]/following::td[3]/span");
        scrollToElement(priceField);
        return getText(priceField);
    }

    /**
     * Clicks Checkout to start the checkout flow.
     *
     * @return the {@link CartSignInPage} the browser moves to
     */
    public CartSignInPage clickCheckoutBtn() {
        scrollToElement(checkoutBtn);
        click(checkoutBtn);
        return new CartSignInPage();
    }

    /**
     * Clicks Continue shopping to leave the cart.
     *
     * @return the {@link HomePage} the browser moves to
     */
    public HomePage clickContinueShoppingBtn() {
        scrollToElement(continueShoppingBtn);
        click(continueShoppingBtn);
        return new HomePage();
    }
}