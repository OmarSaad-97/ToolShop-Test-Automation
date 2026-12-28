package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import org.openqa.selenium.By;

import static com.toolshop.utilities.helpers.ElementUtilities.click;
import static com.toolshop.utilities.helpers.ElementUtilities.scrollToElement;

public class HomePage extends BasePage {

    private static final By signInBtn = By.xpath("//a[text()='Sign in']");
    private static final By categoriesDropdown = By.xpath("//button[@data-test='nav-categories']");
    private static final By contactBtn = By.xpath("//a[text()='Contact']");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");
    private static final By headerLogoLink = By.id("Layer_1");
    private static final By product1 = By.xpath("//h5[text()='Combination Pliers']");
    private static final By product2 = By.xpath("//h5[text()='Pliers']");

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

    public void clickCategoriesDropdown(){
        scrollToElement(categoriesDropdown);
        click(categoriesDropdown);
    }



}
