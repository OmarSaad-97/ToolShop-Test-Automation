package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import com.toolshop.ui.pages.Cart.CartPage;
import org.openqa.selenium.By;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

/**
 * Page object for a product detail page, such as Combination Pliers.
 * <p>
 * Provides the quantity controls, the Add to cart and Add to favorites buttons, the product
 * name and price, and the alerts shown after an action. The page is reached from
 * {@link HomePage}.
 */
public class ProductPage extends BasePage {

    private static final By quantityInputField = By.id("quantity-input");
    private static final By decreaseQuantityBtn = By.id("btn-decrease-quantity");
    private static final By increaseQuantityBtn = By.id("btn-increase-quantity");
    private static final By addToCartBtn = By.id("btn-add-to-cart");
    private static final By addToFavoritesBtn = By.id("btn-add-to-favorites");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");
    private static final By cartBtn = By.xpath("//a[@data-test='nav-cart']");
    private static final By quantityAlert = By.xpath("//div[text()=' You can order at most 99 of this product. ']");
    private static final By cartAlert = By.xpath("//div[@role='alert']");
    private static final By unitPrice = By.xpath("//span[@data-test='unit-price']");
    private static final By productName = By.xpath("//h1[@data-test='product-name']");


    /**
     * Opens the cart from the header.
     *
     * @return the {@link CartPage} the browser moves to
     */
    public CartPage goToCartPage(){
        scrollToElement(cartBtn);
        click(cartBtn);
        return new CartPage();
    }

    /**
     * Returns the unit price, waiting up to 2 seconds for it to appear.
     *
     * @return the price text as shown on the page, for example {@code "$12.50"}
     */
    public String getUnitPriceText() {
        waitUntilVisible(unitPrice,2);
        return getText(unitPrice);
    }

    /**
     * Clicks the alert shown after an action, such as "Product added to shopping cart."
     */
    public void clickAlert() {
        waitUntilVisible(cartAlert,2);
        click(cartAlert);
    }

    /**
     * Returns the quantity limit message, waiting up to 2 seconds for it to appear.
     *
     * @return the message text
     */
    public String getQuantityAlertText() {
        waitUntilVisible(quantityAlert,2);
        return getText(quantityAlert);
    }

    /**
     * Returns the text of the cart alert, waiting up to 2 seconds for it to appear.
     *
     * @return the alert text
     */
    public String getCartAlertText() {
        waitUntilVisible(cartAlert,2);
        return getText(cartAlert);
    }

    /**
     * Returns the value currently in the quantity field.
     * <p>
     * Reads the {@code value} attribute, because {@code getText()} returns an empty string
     * for input elements.
     *
     * @return the quantity as a string, for example {@code "3"}
     */
    public String getQuantity(){
        scrollToElement(quantityInputField);
        return getAttribute(quantityInputField,"value");
    }

    /**
     * Returns the product's name from the page heading.
     *
     * @return the product name
     */
    public String getProductName(){
        scrollToElement(productName);
        return getText(productName);
    }

    /**
     * Types a quantity into the quantity field. Does not clear the field first.
     *
     * @param quantity the quantity to enter
     */
    public void setQuantity(String quantity){
        scrollToElement(quantityInputField);
        setText(quantityInputField,quantity);
    }

    /**
     * Returns to the Home page using the header's home link.
     *
     * @return the {@link HomePage} the browser moves to
     */
    public HomePage clickHomeBtn(){
        scrollToElement(homeBtn);
        click(homeBtn);
        return new HomePage();
    }

    /** Clicks Add to favorites. */
    public void clickAddToFavoritesBtn(){
        scrollToElement(addToFavoritesBtn);
        click(addToFavoritesBtn);
    }

    /** Clicks Add to cart. The success alert appears afterward; read it with {@link #getCartAlertText()}. */
    public void clickAddToCartBtn(){
        scrollToElement(addToCartBtn);
        click(addToCartBtn);
    }

    /** Clicks the + button next to the quantity field. */
    public void clickIncreaseQuantityBtn(){
        scrollToElement(increaseQuantityBtn);
        click(increaseQuantityBtn);
    }

    /** Clicks the - button next to the quantity field. */
    public void clickDecreaseQuantityBtn(){
        scrollToElement(decreaseQuantityBtn);
        click(decreaseQuantityBtn);
    }

}