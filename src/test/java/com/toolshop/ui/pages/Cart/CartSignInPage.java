package com.toolshop.ui.pages.Cart;

import com.toolshop.ui.pages.AccountPage;
import com.toolshop.ui.pages.ForgotPasswordPage;
import com.toolshop.ui.pages.HomePage;
import com.toolshop.ui.pages.RegistrationPage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.ElementUtilities.click;
import static com.toolshop.utilities.helpers.ElementUtilities.scrollToElement;
import static com.toolshop.utilities.helpers.ElementUtilities.setText;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

public class CartSignInPage extends CartPage{

    private static final By continueAsGuestTab = By.xpath("//a[contains(text(),'Guest')]");
    private static final By emailField = By.id("email");
    private static final By passwordField = By.id("password");
    private static final By loginBtn = By.xpath("//input[@value='Login']");
    private static final By registerLink = By.xpath("//a[@data-test='register-link']");
    private static final By forgotPasswordLink = By.xpath("//a[text()='Forgot your Password?']");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");
    private static final By passwordErrorText = By.id("password-error");
    private static final By emailErrorText = By.id("email-error");
    private static final By ProceedBtn = By.xpath("//button[@data-test='proceed-2']");

    private static final By guestEmailField = By.id("guest-email");
    private static final By guestFirstNameField = By.id("guest-first-name");
    private static final By guestLastNameField = By.id("guest-last-name");
    private static final By guestSubmitBtn = By.xpath("//input[@data-test='guest-submit']");
    private static final By guestProceedBtn = By.xpath("//button[@data-test='proceed-2-guest']");
    private static final By anyError = By.cssSelector("[id$='-error']");


    public boolean guestProceedBtnIsLoaded() {
        try {
            waitUntilVisible(guestProceedBtn,10);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getPasswordErrorText(){
        scrollToElement(passwordErrorText);
        return getText(passwordErrorText);
    }

    public String getEmailErrorText(){
        scrollToElement(emailErrorText);
        return getText(emailErrorText);
    }

    public void clickGuestSubmitBtn(){
        waitUntilVisible(guestSubmitBtn,10);
        scrollToElement(guestSubmitBtn);
        click(guestSubmitBtn);

    }

    public RegistrationPage clickContinueAsGuestTab(){
        scrollToElement(continueAsGuestTab);
        click(continueAsGuestTab);
        return new RegistrationPage();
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

    public void clickLoginBtn(){
        scrollToElement(loginBtn);
        click(loginBtn);
    }
    public CartBillingPage clickProceedBtn(){
        waitUntilVisible(ProceedBtn,10);
        scrollToElement(ProceedBtn);
        click(ProceedBtn);
        return new CartBillingPage();
    }

    public CartBillingPage clickGuestProceedBtn(){
        waitUntilVisible(guestProceedBtn,10);
        scrollToElement(guestProceedBtn);
        click(guestProceedBtn);
        return new CartBillingPage();
    }

    public void setEmail(String email){
        scrollToElement(emailField);
        setText(emailField,email);
    }

    public void setPassword(String password){
        scrollToElement(passwordField);
        setText(passwordField,password);
    }

    public void setGuestEmail(String email){
        scrollToElement(guestEmailField);
        setText(guestEmailField,email);
    }

    public void setGuestFirstName(String password){
        scrollToElement(guestFirstNameField);
        setText(guestFirstNameField,password);
    }

    public void setGuestLastName(String password){
        scrollToElement(guestLastNameField);
        setText(guestLastNameField,password);
    }

    public boolean isLoaded() {
        try {
            waitUntilVisible(loginBtn,10);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Visible error texts: inline field errors and the banner under Send. */
    public List<String> getVisibleErrors() {
        return driver.findElements(anyError).stream()
                .filter(WebElement::isDisplayed)
                .map(e -> e.getText().trim())
                .filter(text -> !text.isEmpty())
                .toList();
    }

    /** Waits up to 2 seconds for either an error or the success message. */
    public void waitForOutcome() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(d -> !getVisibleErrors().isEmpty() || isProceedBtnDisplayed());
        } catch (TimeoutException ignored) {
            // Let the test's assertion report the state.
        }
    }

    public boolean isProceedBtnDisplayed() {
        return driver.findElements(ProceedBtn).stream()
                .anyMatch(WebElement::isDisplayed);
    }
}
