package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import org.openqa.selenium.By;

import static com.toolshop.utilities.helpers.ElementUtilities.*;

public class ProductPage extends BasePage {

    private static final By quantityInputField = By.id("quantity-input");
    private static final By decreaseQuantityBtn = By.id("btn-decrease-quantitys");
    private static final By increaseQuantityBtn = By.id("btn-increase-quantity");
    private static final By addToCartBtn = By.id("btn-add-to-cart");
    private static final By addToFavoritesBtn = By.id("btn-add-to-favorites");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");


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
