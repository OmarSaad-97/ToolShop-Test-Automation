package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

/**
 * Page object for the account Register form, reached from {@link SignInPage#clickRegisterLink()}.
 * <p>
 * Provides setters for each registration field, a submit button, and helpers for reading
 * validation errors. Submitting valid data redirects to {@link SignInPage}.
 * <p>
 * Setters for {@code country} skip blank values, because the placeholder option is disabled
 * and is already selected on a fresh form. Other setters type the value as given, including
 * an empty string.
 */
public class RegistrationPage extends BasePage {

    private static final By firstNameField = By.id("first_name");
    private static final By lastNameField = By.id("last_name");
    private static final By dobField = By.id("dob");
    private static final By countryDropdown = By.id("country");
    private static final By postalCodeField = By.id("postal_code");
    private static final By houseNumberField = By.id("house_number");
    private static final By stateField = By.id("state");
    private static final By cityField = By.id("city");
    private static final By streetField = By.id("street");
    private static final By phoneField = By.id("phone");
    private static final By emailField = By.id("email");
    private static final By passwordField = By.id("password");
    private static final By submitBtn = By.xpath("//button[@type='submit']");
    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");

    private static final By anyError = By.cssSelector(".help-block, [data-test$='-error']");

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
     * Clicks Submit and returns the page the browser lands on.
     * <p>
     * Returns a {@link SignInPage} even when the submit fails, so callers that expect errors
     * should use {@link #waitForOutcome()} and {@link #getVisibleErrors()} instead.
     *
     * @return a {@link SignInPage} object for the page after submit
     */
    public SignInPage clickSubmitBtn(){
        scrollToElement(submitBtn);
        click(submitBtn);
        return new SignInPage();
    }

    /**
     * Clicks Submit without returning a page object. Not used by the current tests; kept for
     * callers that only need the click.
     */
    public void submit() {
        scrollToElement(submitBtn);
        click(submitBtn);
    }

    /**
     * Types the first name.
     *
     * @param firstName the first name to enter
     */
    public void setFirstName(String firstName) {
        waitUntilVisible(firstNameField,2);
        scrollToElement(firstNameField);
        setText(firstNameField, firstName);
    }

    /**
     * Types the last name.
     *
     * @param lastName the last name to enter
     */
    public void setLastName(String lastName) {
        waitUntilVisible(lastNameField,2);
        scrollToElement(lastNameField);
        setText(lastNameField, lastName);
    }

    /**
     * Types the date of birth in the format the field expects.
     *
     * @param dob the date of birth to enter
     */
    public void setDob(String dob) {
        waitUntilVisible(dobField,2);
        scrollToElement(dobField);
        setText(dobField, dob);
    }

    /**
     * Selects a country by its visible label.
     * <p>
     * A blank value is ignored, so the disabled placeholder stays selected.
     *
     * @param country the visible country label, such as {@code "Germany"}; blank to skip
     */
    public void setCountry(String country) {
        waitUntilVisible(countryDropdown,2);
        scrollToElement(countryDropdown);
        if (country.isBlank()) {
            return ;  // placeholder option with value=""
        } else {
            selectDropdownByVisibleText(countryDropdown,country);
        }
    }

    /**
     * Types the postal code.
     *
     * @param postalCode the postal code to enter
     */
    public void setPostalCode(String postalCode) {
        waitUntilVisible(postalCodeField,2);
        scrollToElement(postalCodeField);
        setText(postalCodeField, postalCode);
    }

    /**
     * Types the house number.
     *
     * @param houseNumber the house number to enter
     */
    public void setHouseNumber(String houseNumber) {
        waitUntilVisible(houseNumberField,2);
        scrollToElement(houseNumberField);
        setText(houseNumberField, houseNumber);
    }

    /**
     * Types the state or province.
     *
     * @param state the state to enter
     */
    public void setState(String state) {
        waitUntilVisible(stateField,2);
        scrollToElement(stateField);
        setText(stateField, state);
    }

    /**
     * Types the city.
     *
     * @param city the city to enter
     */
    public void setCity(String city) {
        waitUntilVisible(cityField,2);
        scrollToElement(cityField);
        setText(cityField, city);
    }

    /**
     * Types the street name.
     *
     * @param street the street to enter
     */
    public void setStreet(String street) {
        waitUntilVisible(streetField,2);
        scrollToElement(streetField);
        setText(streetField, street);
    }

    /**
     * Types the phone number.
     *
     * @param phone the phone number to enter
     */
    public void setPhone(String phone) {
        waitUntilVisible(phoneField,2);
        scrollToElement(phoneField);
        setText(phoneField, phone);
    }

    /**
     * Types the email address.
     *
     * @param email the email address to enter
     */
    public void setEmail(String email){
        waitUntilVisible(emailField,2);
        scrollToElement(emailField);
        setText(emailField,email);
    }

    /**
     * Types the password.
     *
     * @param password the password to enter
     */
    public void setPassword(String password) {
        waitUntilVisible(passwordField,2);
        scrollToElement(passwordField);
        setText(passwordField, password);
    }


    /**
     * Collects the text of every visible validation message on the page.
     * <p>
     * Covers {@code .help-block} elements and any element whose {@code data-test} ends in
     * {@code -error}. Hidden elements and empty text are excluded.
     *
     * @return the visible, non-empty error messages; an empty list if none are shown
     */
    public List<String> getVisibleErrors() {
        return driver.findElements(anyError).stream()
                .filter(WebElement::isDisplayed)
                .map(e -> e.getText().trim())
                .filter(text -> !text.isEmpty())
                .toList();
    }

    /**
     * Waits up to 2 seconds for a validation error or for the Sign in page to appear.
     * <p>
     * A successful registration redirects to Sign in, so the wait ends early in that case.
     * Returns without failing on timeout. Callers should check the outcome with their own
     * assertions.
     */
    public void waitForOutcome() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(d -> !getVisibleErrors().isEmpty() || new SignInPage().isLoaded());
        } catch (TimeoutException ignored) {
            // Let the test's assertion report the state.
        }
    }

}