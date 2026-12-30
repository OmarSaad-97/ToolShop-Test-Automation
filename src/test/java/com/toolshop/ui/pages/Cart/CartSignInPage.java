package com.toolshop.ui.pages.Cart;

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

/**
 * Page object for the sign-in step of the checkout flow (cart, then Checkout).
 * <p>
 * The page has two forms: a registered-user login (email, password, Login, then Proceed) and
 * a guest form (guest email, first name, last name, Submit, then Proceed). Tests choose one
 * path with the Continue as Guest tab.
 * <p>
 * This class extends {@link CartPage} so it can reuse the cart helpers. It does not share
 * the cart's state.
 */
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
    private static final By anyError = By.cssSelector(".help-block, [id$='-error']");


    /**
     * Checks whether the guest Proceed button appears, waiting up to 10 seconds.
     *
     * @return {@code true} if the button is visible, {@code false} if the wait times out
     */
    public boolean guestProceedBtnIsLoaded() {
        try {
            waitUntilVisible(guestProceedBtn,10);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Returns the error shown under the password field.
     *
     * @return the error text, or an empty string if none is shown
     */
    public String getPasswordErrorText(){
        scrollToElement(passwordErrorText);
        return getText(passwordErrorText);
    }

    /**
     * Returns the error shown under the email field.
     *
     * @return the error text, or an empty string if none is shown
     */
    public String getEmailErrorText(){
        scrollToElement(emailErrorText);
        return getText(emailErrorText);
    }

    /**
     * Waits up to 10 seconds for the guest Submit button, then clicks it. Submits the guest
     * form. The Proceed button appears after this succeeds.
     */
    public void clickGuestSubmitBtn(){
        waitUntilVisible(guestSubmitBtn,10);
        scrollToElement(guestSubmitBtn);
        click(guestSubmitBtn);

    }

    /**
     * Switches to the Continue as Guest tab, which shows the guest form on this page.
     * <p>
     *
     */
    public void clickContinueAsGuestTab(){
        scrollToElement(continueAsGuestTab);
        click(continueAsGuestTab);
    }

    /**
     * Opens the Register form from the checkout sign-in page.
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
     * Returns to the Home page using the header's home link. Leaves the checkout flow.
     *
     * @return the {@link HomePage} the browser moves to
     */
    public HomePage clickHomeBtn(){
        scrollToElement(homeBtn);
        click(homeBtn);
        return new HomePage();
    }

    /**
     * Clicks Login for a registered user. Does not check whether the login succeeded. Call
     * {@link #waitForOutcome()} and then {@link #clickProceedBtn()} to continue.
     */
    public void clickLoginBtn(){
        scrollToElement(loginBtn);
        click(loginBtn);
    }

    /**
     * Waits up to 10 seconds for the registered-user Proceed button, then clicks it.
     *
     * @return the {@link CartBillingPage} the browser moves to
     */
    public CartBillingPage clickProceedBtn(){
        waitUntilVisible(ProceedBtn,10);
        scrollToElement(ProceedBtn);
        click(ProceedBtn);
        return new CartBillingPage();
    }

    /**
     * Waits up to 10 seconds for the guest Proceed button, then clicks it.
     *
     * @return the {@link CartBillingPage} the browser moves to
     */
    public CartBillingPage clickGuestProceedBtn(){
        waitUntilVisible(guestProceedBtn,10);
        scrollToElement(guestProceedBtn);
        click(guestProceedBtn);
        return new CartBillingPage();
    }

    /**
     * Types the registered-user email. Does not clear the field first.
     *
     * @param email the email address to enter
     */
    public void setEmail(String email){
        scrollToElement(emailField);
        setText(emailField,email);
    }

    /**
     * Types the registered-user password. Does not clear the field first.
     *
     * @param password the password to enter
     */
    public void setPassword(String password){
        scrollToElement(passwordField);
        setText(passwordField,password);
    }

    /**
     * Types the guest email. Does not clear the field first.
     *
     * @param email the email address to enter
     */
    public void setGuestEmail(String email){
        scrollToElement(guestEmailField);
        setText(guestEmailField,email);
    }

    /**
     * Types the guest first name. Does not clear the field first.
     *
     * @param firstName the first name to enter
     */
    public void setGuestFirstName(String firstName){
        scrollToElement(guestFirstNameField);
        setText(guestFirstNameField,firstName);
    }

    /**
     * Types the guest last name. Does not clear the field first.
     *
     * @param lastName the last name to enter
     */
    public void setGuestLastName(String lastName){
        scrollToElement(guestLastNameField);
        setText(guestLastNameField,lastName);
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

    /**
     * Collects the text of every visible validation message on the page.
     * <p>
     * Covers {@code .help-block} elements and any element whose id ends in {@code -error}.
     * Hidden elements and empty text are excluded.
     *
     * @return the visible, non-empty error messages; an empty list if none are shown
     */
    public List<String> getVisibleErrors() {
        return findElements(anyError).stream()
                .filter(WebElement::isDisplayed)
                .map(e -> e.getText().trim())
                .filter(text -> !text.isEmpty())
                .toList();
    }

    /**
     * Waits up to 2 seconds for a validation error or the registered-user Proceed button.
     * <p>
     * Returns without failing on timeout. Callers should check the outcome with their own
     * assertions.
     */
    public void waitForOutcome() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(d -> !getVisibleErrors().isEmpty() || isProceedBtnDisplayed());
        } catch (TimeoutException ignored) {
            // Let the test's assertion report the state.
        }
    }

    /**
     * Checks whether the registered-user Proceed button is displayed. Does not wait.
     *
     * @return {@code true} if the button is visible, {@code false} otherwise
     */
    public boolean isProceedBtnDisplayed() {
        return driver.findElements(ProceedBtn).stream()
                .anyMatch(WebElement::isDisplayed);
    }
}