package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import org.openqa.selenium.By;

import static com.toolshop.utilities.helpers.ElementUtilities.*;

public class ForgotPasswordPage extends BasePage {

    private static final By setNewPasswordBtn = By.xpath("//input[@data-test='forgot-password-submit']");
    private static final By emailField = By.id("email");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");

    public HomePage clickHomeBtn(){
        scrollToElement(homeBtn);
        click(homeBtn);
        return new HomePage();
    }

    public void clickSetNewPasswordBtn()
    {
        scrollToElement(setNewPasswordBtn);
        click(setNewPasswordBtn);
    }

    public void setEmail(String email){
        scrollToElement(emailField);
        setText(emailField,email);
    }

}
