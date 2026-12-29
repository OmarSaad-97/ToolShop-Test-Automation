package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import com.toolshop.ui.pages.Cart.CartPage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import static com.toolshop.utilities.helpers.ElementUtilities.click;
import static com.toolshop.utilities.helpers.ElementUtilities.scrollToElement;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

public class HomePage extends BasePage {

    private static final By signInBtn = By.xpath("//a[text()='Sign in']");
    private static final By categoriesDropdown = By.xpath("//button[@data-test='nav-categories']");
    private static final By contactBtn = By.xpath("//a[text()='Contact']");
    private static final By cartBtn = By.xpath("//a[@data-test='nav-cart']");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");
    private static final By headerLogoLink = By.id("Layer_1");
    private static final By product1 = By.xpath("//img[@alt='Combination Pliers']");
    private static final By product2 = By.xpath("//img[@alt='Pliers']");

    public SignInPage goToSignInPage(){
        scrollToElement(signInBtn);
        click(signInBtn);
        return new SignInPage();
    }

    public ContactPage goToContactPage(){
        scrollToElement(contactBtn);
        click(contactBtn);
        return new ContactPage();
    }

    public ProductPage goToProduct1Page(){
        waitUntilVisible(product1,5);
        scrollToElement(product1);
        click(product1);
        return new ProductPage();
    }

    public ProductPage goToProduct2Page(){
        waitUntilVisible(product2,5);
        scrollToElement(product2);
        click(product2);
        return new ProductPage();
    }

    public CartPage goToCartPage(){
        scrollToElement(cartBtn);
        click(cartBtn);
        return new CartPage();
    }

    public void clickCategoriesDropdown(){
        scrollToElement(categoriesDropdown);
        click(categoriesDropdown);
    }

    public boolean isLoaded() {
        try {
            waitUntilVisible(product1,10);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

}
