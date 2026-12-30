package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import com.toolshop.utilities.enums.ContactSubject;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.ElementUtilities.setText;
import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;
import static java.util.Map.entry;

/**
 * Page object for the Contact form, reached from {@link HomePage#goToContactPage()}.
 * <p>
 * Provides setters for the form fields, the Send button, and helpers for reading validation
 * errors and the success message. After Send, the browser stays on this page, so the success
 * message and errors are read from here.
 */
public class ContactPage extends BasePage {

    private static final By homeBtn = By.xpath("//a[@data-test='nav-home']");
    private static final By helloMessageText = By.xpath("//div[@class='row mb-3']");
    private static final By subjectField = By.id("subject");
    private static final By messageField = By.id("message");
    private static final By firstNameField = By.id("first_name");
    private static final By lastNameField = By.id("last_name");
    private static final By emailField = By.id("email");
    private static final By attachmentField = By.id("attachment");
    private static final By sendBtn = By.xpath("//input[@data-test='contact-submit']");
    private static final By anyError = By.cssSelector(".help-block, [data-test$='-error']");

    private static final By subjectErrorText = By.id("subject-error");
    private static final By messageErrorText = By.id("message-error");
    private static final By firstNameErrorText = By.id("first-name-error");
    private static final By lastNameErrorText = By.id("last-name-error");
    private static final By emailErrorText = By.id("email-error");
    private static final By successfulMessage = By.xpath("//div[text()=' Thanks for your message! We will contact you shortly. ']");
    private static final By helpBlockMessage = By.xpath("//div[@class='help-block']");

    /**
     * Returns the success message shown after a valid submit.
     *
     * @return the message text
     */
    public String getSuccessfulMessageText() {
        scrollToElement(successfulMessage);
        return getText(successfulMessage);
    }

    /**
     * Returns the first {@code .help-block} message on the page.
     *
     * @return the message text
     */
    public String getHelpBlockMessageText() {
        scrollToElement(helpBlockMessage);
        return getText(helpBlockMessage);
    }

    /**
     * Returns the error shown under the first name field.
     *
     * @return the error text, or an empty string if none is shown
     */
    public String getFirstNameErrorText() {
        scrollToElement(firstNameErrorText);
        return getText(firstNameErrorText);
    }

    /**
     * Returns the error shown under the last name field.
     *
     * @return the error text, or an empty string if none is shown
     */
    public String getLastNameErrorText() {
        scrollToElement(lastNameErrorText);
        return getText(lastNameErrorText);
    }

    /**
     * Returns the error shown under the email field.
     *
     * @return the error text, or an empty string if none is shown
     */
    public String getEmailErrorText() {
        scrollToElement(emailErrorText);
        return getText(emailErrorText);
    }

    /**
     * Returns the error shown under the subject field.
     *
     * @return the error text, or an empty string if none is shown
     */
    public String getSubjectErrorText(){
        scrollToElement(subjectErrorText);
        return getText(subjectErrorText);
    }

    /**
     * Returns the error shown under the message field.
     *
     * @return the error text, or an empty string if none is shown
     */
    public String getMessageErrorText(){
        scrollToElement(messageErrorText);
        return getText(messageErrorText);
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
     * Returns the greeting text shown at the top of the form.
     *
     * @return the text of the first {@code row mb-3} element
     */
    public String getHelloMessageText(){
        scrollToElement(helloMessageText);
        return getText(helloMessageText);
    }

    /**
     * Clicks Send.
     * <p>
     * The browser stays on this page after Send, so the return value is misleading. Read the
     * result with {@link #waitForOutcome()}, {@link #getVisibleErrors()}, and
     * {@link #isSuccessMessageDisplayed()}.
     *
     */
    public void clickSendBtn(){
        scrollToElement(sendBtn);
        click(sendBtn);
    }

    /**
     * Types the message. Does not clear the field first.
     *
     * @param message the message text to enter
     */
    public void setMessage(String message){
        scrollToElement(messageField);
        setText(messageField,message);
    }

    /**
     * Selects a subject by its visible label, such as {@code "Payments"}.
     * <p>
     * Selection uses {@code selectDropdownByVisibleText}, so the option's {@code value}
     * attribute (for example {@code "payments"}) does not match. A blank value is ignored,
     * and the disabled placeholder stays selected.
     *
     * @param subject the visible subject label; blank to skip
     */
    public void setSubject(String subject) {
        waitUntilVisible(subjectField,2);
        scrollToElement(subjectField);
        if (subject.isBlank()) {
            return ;  // placeholder option with value=""
        } else {
            selectDropdownByVisibleText(subjectField,subject);
        }
    }

    /**
     * Returns the visible label of the currently selected subject.
     *
     * @return the label, for example {@code "Payments"}
     */
    public String getSelectedSubject() {
        return getDropdownText (subjectField);

    }

    /**
     * Types the first name.
     *
     * @param firstName the first name to enter
     */
    public void setFirstName(String firstName){
        scrollToElement(firstNameField);
        setText(firstNameField,firstName);
    }

    /**
     * Types the last name.
     *
     * @param lastName the last name to enter
     */
    public void setLastName(String lastName){
        scrollToElement(lastNameField);
        setText(lastNameField,lastName);
    }

    /**
     * Types the email address.
     *
     * @param email the email address to enter
     */
    public void setEmail(String email){
        scrollToElement(emailField);
        setText(emailField,email);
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
     * Waits up to 2 seconds for a validation error or the success message.
     * <p>
     * Returns without failing on timeout. Callers should check the outcome with their own
     * assertions.
     */
    public void waitForOutcome() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(d -> !getVisibleErrors().isEmpty() || isSuccessMessageDisplayed());
        } catch (TimeoutException ignored) {
            // Let the test's assertion report the state.
        }
    }

    /**
     * Checks whether the success message is displayed. Does not wait.
     *
     * @return {@code true} if the success message is visible, {@code false} otherwise
     */
    public boolean isSuccessMessageDisplayed() {
        return driver.findElements(successfulMessage).stream()
                .anyMatch(WebElement::isDisplayed);
    }

}