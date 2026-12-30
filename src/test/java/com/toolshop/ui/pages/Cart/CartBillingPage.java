package com.toolshop.ui.pages.Cart;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilClickable;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

/**
 * Page object for the "Billing Address" step of the checkout flow.
 * <p>
 * Reached from {@link CartSignInPage} after the user signs in or continues as a guest.
 * Provides setters for the billing fields, the Proceed button that moves to payment, and
 * helpers for reading validation errors.
 * <p>
 * Setters for {@code country} skip blank values, because the placeholder option is disabled.
 * The other setters type the value as given, including an empty string.
 * <p>
 * This class extends {@link CartPage} so it can reuse the cart helpers.
 */
public class CartBillingPage extends CartPage {
    private static final By proceedBtn = By.xpath("//button[@data-test='proceed-3']");
    private static final By pageTitle = By.xpath("//h3[text()='Billing Address']");

    private static final By countryDropdown = By.id("country");
    private static final By postalCodeField = By.id("postal_code");
    private static final By houseNumberField = By.id("house_number");
    private static final By stateField = By.id("state");
    private static final By cityField = By.id("city");
    private static final By streetField = By.id("street");

    private static final By anyError = By.cssSelector(".help-block, [data-test$='-error']");

    /**
     * Checks whether the Billing Address heading is visible.
     *
     * @return {@code true} if the page is shown, {@code false} otherwise
     */
    public boolean isPageLoaded() {
        return isLoaded(pageTitle);
    }

    /**
     * Same check as {@link #isPageLoaded()}. Kept under this name so tests read in terms of
     * the checkout section.
     *
     * @return {@code true} if the page is shown, {@code false} otherwise
     */
    public boolean isSectionLoaded() {
        return isLoaded(pageTitle);
    }

    /**
     * Checks whether the Proceed button is enabled.
     *
     * @return {@code true} if the button is enabled, {@code false} otherwise
     */
    public boolean isBtnEnabled() {
        return isEnabled(proceedBtn);
    }

    /**
     * Waits up to 10 seconds for the Proceed button to become enabled, then clicks it.
     *
     * @return the {@link CartPaymentPage} the browser moves to
     * @throws org.openqa.selenium.TimeoutException if the button stays disabled
     */
    public CartPaymentPage clickProceedBtn() {
        waitUntilClickable(proceedBtn,10);
        scrollToElement(proceedBtn);
        click(proceedBtn);
        return new CartPaymentPage();
    }

    /**
     * Selects a country by its visible label. A blank value is ignored, so the disabled
     * placeholder stays selected.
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
     * Waits up to 2 seconds for a validation error or for the payment section to appear.
     * <p>
     * Returns without failing on timeout. Callers should check the outcome with their own
     * assertions.
     */
    public void waitForOutcome() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(d -> !getVisibleErrors().isEmpty() || new CartPaymentPage().isSectionLoaded());
        } catch (TimeoutException ignored) {
            // Let the test's assertion report the state.
        }
    }
}