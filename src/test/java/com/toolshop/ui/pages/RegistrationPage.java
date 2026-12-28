package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;
import static java.util.Map.entry;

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

        private static final By firstNameErrorText = By.id("first_name-error");
        private static final By lastNameErrorText = By.id("last_name-error");
        private static final By dobErrorText = By.id("dob-error");
        private static final By countryErrorText = By.id("country-error");
        private static final By postalCodeErrorText = By.id("postal_code-error");
        private static final By houseNumberErrorText = By.id("house_number-error");
        private static final By stateErrorText = By.id("state-error");
        private static final By cityErrorText = By.id("city-error");
        private static final By streetErrorText = By.id("street-error");
        private static final By phoneErrorText = By.id("phone-error");
        private static final By passwordErrorText = By.id("password-error");
        private static final By emailErrorText = By.id("email-error");

    public HomePage clickHomeBtn(){
        scrollToElement(homeBtn);
        click(homeBtn);
        return new HomePage();
    }

    public SignInPage clickSubmitBtn(){
        scrollToElement(submitBtn);
        click(submitBtn);
        return new SignInPage();
    }

    public void submit() {
        scrollToElement(submitBtn);
        click(submitBtn);
    }

    public void setFirstName(String firstName) {
        waitUntilVisible(firstNameField,2);
        scrollToElement(firstNameField);
        setText(firstNameField, firstName);
    }

    public void setLastName(String lastName) {
        waitUntilVisible(lastNameField,2);
        scrollToElement(lastNameField);
        setText(lastNameField, lastName);
    }

    public void setDob(String dob) {
        waitUntilVisible(dobField,2);
        scrollToElement(dobField);
        setText(dobField, dob);
    }

    public void setCountry(String country) {
        waitUntilVisible(countryDropdown,2);
        scrollToElement(countryDropdown);
        new Select(driver.findElement(countryDropdown)).selectByVisibleText(country);
    }

    public void setPostalCode(String postalCode) {
        waitUntilVisible(postalCodeField,2);
        scrollToElement(postalCodeField);
        setText(postalCodeField, postalCode);
    }

    public void setHouseNumber(String houseNumber) {
        waitUntilVisible(houseNumberField,2);
        scrollToElement(houseNumberField);
        setText(houseNumberField, houseNumber);
    }

    public void setState(String state) {
        waitUntilVisible(stateField,2);
        scrollToElement(stateField);
        setText(stateField, state);
    }

    public void setCity(String city) {
        waitUntilVisible(cityField,2);
        scrollToElement(cityField);
        setText(cityField, city);
    }

    public void setStreet(String street) {
        waitUntilVisible(streetField,2);
        scrollToElement(streetField);
        setText(streetField, street);
    }

    public void setPhone(String phone) {
        waitUntilVisible(phoneField,2);
        scrollToElement(phoneField);
        setText(phoneField, phone);
    }

    public void setEmail(String email){
        waitUntilVisible(emailField,2);
        scrollToElement(emailField);
        setText(emailField,email);
    }

    public void setPassword(String password) {
        waitUntilVisible(passwordField,2);
        scrollToElement(passwordField);
        setText(passwordField, password);
    }

    public String getFirstNameErrorText() {
        scrollToElement(firstNameErrorText);
        return getText(firstNameErrorText);
    }

    public String getLastNameErrorText() {
        scrollToElement(lastNameErrorText);
        return getText(lastNameErrorText);
    }

    public String getDobErrorText() {
        scrollToElement(dobErrorText);
        return getText(dobErrorText);
    }

    public String getCountryErrorText() {
        scrollToElement(countryErrorText);
        return getText(countryErrorText);
    }

    public String getPostalCodeErrorText() {
        scrollToElement(postalCodeErrorText);
        return getText(postalCodeErrorText);
    }

    public String getHouseNumberErrorText() {
        scrollToElement(houseNumberErrorText);
        return getText(houseNumberErrorText);
    }

    public String getStateErrorText() {
        scrollToElement(stateErrorText);
        return getText(stateErrorText);
    }

    public String getCityErrorText() {
        scrollToElement(cityErrorText);
        return getText(cityErrorText);
    }

    public String getStreetErrorText() {
        scrollToElement(streetErrorText);
        return getText(streetErrorText);
    }

    public String getPhoneErrorText() {
        scrollToElement(phoneErrorText);
        return getText(phoneErrorText);
    }

    public String getEmailErrorText() {
        scrollToElement(emailErrorText);
        return getText(emailErrorText);
    }

    public String getPasswordErrorText() {
        scrollToElement(passwordErrorText);
        return getText(passwordErrorText);
    }

    private static final Map<String, By> ERROR_LOCATORS = Map.ofEntries(
            entry("first_name", firstNameErrorText),
            entry("last_name", lastNameErrorText),
            entry("dob", dobErrorText),
            entry("country", countryErrorText),
            entry("postal_code", postalCodeErrorText),
            entry("house_number", houseNumberErrorText),
            entry("state", stateErrorText),
            entry("city", cityErrorText),
            entry("street", streetErrorText),
            entry("phone", phoneErrorText),
            entry("email", emailErrorText),
            entry("password", passwordErrorText)
    );
    /**
     * Returns the text of every error message currently shown, keyed by field name.
     * Does not wait, so fields without an error are checked once and skipped.
     */
    public Map<String, String> getShownErrors() {
        Map<String, String> shown = new LinkedHashMap<>();
        ERROR_LOCATORS.forEach((field, locator) -> {
            List<WebElement> found = driver.findElements(locator);
            if (!found.isEmpty() && !found.get(0).getText().isBlank()) {
                shown.put(field, found.get(0).getText());
            }
        });
        return shown;
    }

}
