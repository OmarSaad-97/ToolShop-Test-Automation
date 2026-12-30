package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

/**
 * Page object for the account Sign in page (reached from the header's "Sign in" link).
 * <p>
 * Provides the email and password fields, the Login button, and links to Register,
 * Forgot password, and Home. A successful login opens {@link AccountPage}.
 */
public class SignInPage extends BasePage {

    private static final By emailField = By.id("email");
    private static final By passwordField = By.id("password");
    private static final By loginBtn = By.xpath("//input[@value='Login']");
    private static final By registerLink = By.xpath("//a[@data-test='register-link']");
    private static final By forgotPasswordLink = By.xpath("//a[text()='Forgot your Password?']");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");
    private static final By passwordErrorText = By.id("password-error");
    private static final By emailErrorText = By.id("email-error");

    /**
     * Returns the inline error shown under the password field.
     *
     * @return the error text, or an empty string if none is shown
     */
    public String getPasswordErrorText(){
        scrollToElement(passwordErrorText);
        return getText(passwordErrorText);
    }

    /**
     * Returns the inline error shown under the email field.
     *
     * @return the error text, or an empty string if none is shown
     */
    public String getEmailErrorText(){
        scrollToElement(emailErrorText);
        return getText(emailErrorText);
    }

    /**
     * Opens the Register form.
     *
     * @return the {@link RegistrationPage} the browser moves to
     */
    public RegistrationPage clickRegisterLink(){
        scrollToElement(registerLink);
        click(registerLink);
        return new RegistrationPage();
    }

    /**
     * Opens the Forgot password page.
     *
     * @return the {@link ForgotPasswordPage} the browser moves to
     */
    public ForgotPasswordPage clickForgotPasswordLink(){
        scrollToElement(forgotPasswordLink);
        click(forgotPasswordLink);
        return new ForgotPasswordPage();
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

    /**
     * Clicks Login with the current field values.
     * <p>
     * Does not check whether the login succeeded. Callers should assert on the returned page.
     *
     * @return the {@link AccountPage} the browser moves to
     */
    public AccountPage clickLoginBtn(){
        scrollToElement(loginBtn);
        click(loginBtn);
        return new AccountPage();
    }

    /**
     * Types into the email field. Does not clear the field first.
     *
     * @param email the email address to enter
     */
    public void setEmail(String email){
        scrollToElement(emailField);
        setText(emailField,email);
    }

    /**
     * Types into the password field. Does not clear the field first.
     *
     * @param password the password to enter
     */
    public void setPassword(String password){
        scrollToElement(passwordField);
        setText(passwordField,password);
    }

    /**
     * Checks whether the Login button is visible, waiting up to 10 seconds.
     *
     * @return {@code true} if the form is shown, {@code false} if the wait times out
     */
    public boolean isLoaded() {
        try {
            waitUntilVisible(loginBtn,10);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

}