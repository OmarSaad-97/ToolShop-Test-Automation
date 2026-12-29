package com.toolshop.ui.pages.Cart;

import com.toolshop.ui.base.BasePage;
import com.toolshop.ui.pages.HomePage;
import org.openqa.selenium.By;

import static com.toolshop.utilities.helpers.ActionsUtilities.sendCharSeqKeys;
import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;
import static org.openqa.selenium.Keys.BACK_SPACE;
import static org.openqa.selenium.Keys.ENTER;

public class CartPage extends BasePage {

    private static final By continueShoppingBtn = By.xpath("//button[@data-test='continue-shopping']");
    private static final By checkoutBtn = By.xpath("//button[@data-test='proceed-1']");
    private static final By alert = By.xpath("//div[@role='alert']");
    private static final By cartTotal = By.xpath("//td[@data-test='cart-total']");
    private static final By emptyCartMessage = By.xpath("//p[@class='ng-star-inserted']");

    public String getEmptyCartMessage() {
        scrollToElement(emptyCartMessage);
        return getText(emptyCartMessage);
    }

    public String getTotalPrice() {
        scrollToElement(cartTotal);
        return getText(cartTotal);
    }

    public String getAlertText() {
        waitUntilVisible(alert,2);
        return getText(alert);
    }

    public void clickAlert() {
        waitUntilVisible(alert,2);
        click(alert);
    }

    public void setProductQuantity(String productName, String quantity) {
        By quantityField = By.xpath(
                "//td[@class='col-md-4'][.//span[contains(translate(., NBSP, ' '), '"+ productName +"')]]/following::td[1]/input");
        //waitUntilVisible(quantityField,2);
        //clear(quantityField);
        //setText(quantityField,quantity);
        //sendCharSeqKeys(quantityField,quantity);
        click(quantityField);
        sendCharSeqKeys(quantityField,BACK_SPACE);
        sendCharSeqKeys(quantityField,quantity);
        sendCharSeqKeys(quantityField,ENTER);
    }

    public void clickDeleteProduct(String productName) {
        By quantityField = By.xpath(
                "//td[@class='col-md-4'][.//span[contains(translate(., NBSP, ' '), '"+ productName +"')]]/following::td[4]/a");
        scrollToElement(quantityField);
        click(quantityField);
    }

    public String getProductTotalPrice(String productName) {
        By priceField = By.xpath(
                "//td[@class='col-md-4'][.//span[contains(translate(., NBSP, ' '), '"+ productName +"')]]/following::td[3]/span");
        scrollToElement(priceField);
        return getText(priceField);
    }

    public CartSignInPage clickCheckoutBtn() {
        scrollToElement(checkoutBtn);
        click(checkoutBtn);
        return new CartSignInPage();
    }

    public HomePage clickContinueShoppingBtn() {
        scrollToElement(continueShoppingBtn);
        click(continueShoppingBtn);
        return new HomePage();
    }
}
