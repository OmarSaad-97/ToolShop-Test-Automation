package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import com.toolshop.ui.pages.Cart.CartPage;
import org.openqa.selenium.By;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

public class ProductPage extends BasePage {

    private static final By quantityInputField = By.id("quantity-input");
    private static final By decreaseQuantityBtn = By.id("btn-decrease-quantitys");
    private static final By increaseQuantityBtn = By.id("btn-increase-quantity");
    private static final By addToCartBtn = By.id("btn-add-to-cart");
    private static final By addToFavoritesBtn = By.id("btn-add-to-favorites");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");
    private static final By cartBtn = By.xpath("//a[@data-test='nav-cart']");
    private static final By quantityAlert = By.xpath("//div[text()=' You can order at most 99 of this product. ']");
    private static final By cartAlert = By.xpath("//div[@role='alert']");
    private static final By unitPrice = By.xpath("//span[@data-test='unit-price']");
    private static final By productName = By.xpath("//h1[@data-test='product-name']");


    public CartPage goToCartPage(){
        scrollToElement(cartBtn);
        click(cartBtn);
        return new CartPage();
    }

    public String getUnitPriceText() {
        waitUntilVisible(unitPrice,2);
        return getText(unitPrice);
    }

    public void clickAlert() {
        waitUntilVisible(cartAlert,2);
        click(cartAlert);
    }

    public String getQuantityAlertText() {
        waitUntilVisible(quantityAlert,2);
        return getText(quantityAlert);
    }

    public String getCartAlertText() {
        waitUntilVisible(cartAlert,2);
        return getText(cartAlert);
    }

    public String getQuantity(){
        scrollToElement(quantityInputField);
        return getText(quantityInputField);
    }

    public String getProductName(){
        scrollToElement(productName);
        return getText(productName);
    }

    public void setQuantity(String quantity){
        scrollToElement(quantityInputField);
        setText(quantityInputField,quantity);
    }

    public HomePage clickHomeBtn(){
        scrollToElement(homeBtn);
        click(homeBtn);
        return new HomePage();
    }

    public void clickAddToFavoritesBtn(){
        scrollToElement(addToFavoritesBtn);
        click(addToFavoritesBtn);
    }

    public void clickAddToCartBtn(){
        scrollToElement(addToCartBtn);
        click(addToCartBtn);
    }

    public void clickIncreaseQuantityBtn(){
        scrollToElement(increaseQuantityBtn);
        click(increaseQuantityBtn);
    }

    public void clickDecreaseQuantityBtn(){
        scrollToElement(decreaseQuantityBtn);
        click(decreaseQuantityBtn);
    }

}
