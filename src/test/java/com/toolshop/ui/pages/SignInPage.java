package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

public class SignInPage extends BasePage {

    private static final By emailField = By.id("email");
    private static final By passwordField = By.id("password");
    private static final By loginBtn = By.xpath("//input[@value='Login']");
    private static final By registerLink = By.xpath("//a[@data-test='register-link']");
    private static final By forgotPasswordLink = By.xpath("//a[text()='Forgot your Password?']");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");
    private static final By passwordErrorText = By.id("password-error");
    private static final By emailErrorText = By.id("email-error");

    public String getPasswordErrorText(){
        scrollToElement(passwordErrorText);
        return getText(passwordErrorText);
    }

    public String getEmailErrorText(){
        scrollToElement(emailErrorText);
        return getText(emailErrorText);
    }

    public RegistrationPage clickRegisterLink(){
        scrollToElement(registerLink);
        click(registerLink);
        return new RegistrationPage();
    }

    public ForgotPasswordPage clickForgotPasswordLink(){
        scrollToElement(registerLink);
        click(registerLink);
        return new ForgotPasswordPage();
    }

    public HomePage clickHomeBtn(){
        scrollToElement(homeBtn);
        click(homeBtn);
        return new HomePage();
    }

    public AccountPage clickLoginBtn(){
        scrollToElement(loginBtn);
        click(loginBtn);
        return new AccountPage();
    }

    public void setEmail(String email){
        scrollToElement(emailField);
        setText(emailField,email);
    }

    public void setPassword(String password){
        scrollToElement(passwordField);
        setText(passwordField,password);
    }

    public boolean isLoaded() {
        try {
            waitUntilVisible(loginBtn,10);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

}
