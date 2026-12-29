package com.toolshop.ui.pages.Cart;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;

import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

public class CartBillingPage extends CartPage {
    private static final By proceedBtn = By.xpath("//button[@data-test='proceed-3']");
    private static final By pageTitle = By.xpath("//h3[text()='Billing Address']");

    public boolean isLoaded() {
        try {
            waitUntilVisible(pageTitle,10);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isSectionLoaded() {
        return driver.findElements(pageTitle).stream()
                .anyMatch(WebElement::isDisplayed);
    }
}
