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
import static java.util.Map.entry;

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

    public String getSuccessfulMessageText() {
        scrollToElement(successfulMessage);
        return getText(successfulMessage);
    }

    public String getHelpBlockMessageText() {
        scrollToElement(helpBlockMessage);
        return getText(helpBlockMessage);
    }

    public String getFirstNameErrorText() {
        scrollToElement(firstNameErrorText);
        return getText(firstNameErrorText);
    }

    public String getLastNameErrorText() {
        scrollToElement(lastNameErrorText);
        return getText(lastNameErrorText);
    }

    public String getEmailErrorText() {
        scrollToElement(emailErrorText);
        return getText(emailErrorText);
    }

    public String getSubjectErrorText(){
        scrollToElement(subjectErrorText);
        return getText(subjectErrorText);
    }

    public String getMessageErrorText(){
        scrollToElement(messageErrorText);
        return getText(messageErrorText);
    }

    public HomePage clickHomeBtn(){
        scrollToElement(homeBtn);
        click(homeBtn);
        return new HomePage();
    }

    public String getHelloMessageText(){
        scrollToElement(helloMessageText);
        return getText(helloMessageText);
    }

    public HomePage clickSendBtn(){
        scrollToElement(sendBtn);
        click(sendBtn);
        return new HomePage();
    }

    public void setMessage(String message){
        scrollToElement(messageField);
        setText(messageField,message);
    }

    /**
     * Selects a subject from the dropdown. Accepts the option value ("payments")
     * or the display text ("Payments"), so Excel data can use either.
     */
    public void setSubject(String subject) {
        ContactSubject resolved = ContactSubject.fromString(subject);
        selectDropdown(subjectField, subject);
    }

    /** Returns the display text of the currently selected subject, e.g. "Payments". */
    public String getSelectedSubject() {
        return getDropdownText (subjectField);

    }

    public void setFirstName(String firstName){
        scrollToElement(firstNameField);
        setText(firstNameField,firstName);
    }

    public void setLastName(String lastName){
        scrollToElement(lastNameField);
        setText(lastNameField,lastName);
    }

    public void setEmail(String email){
        scrollToElement(emailField);
        setText(emailField,email);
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
                    .until(d -> !getVisibleErrors().isEmpty() || isSuccessMessageDisplayed());
        } catch (TimeoutException ignored) {
            // Let the test's assertion report the state.
        }
    }

    public boolean isSuccessMessageDisplayed() {
        return driver.findElements(successfulMessage).stream()
                .anyMatch(WebElement::isDisplayed);
    }

}
