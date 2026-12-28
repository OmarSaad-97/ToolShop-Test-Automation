package com.toolshop.ui.pages;

import com.toolshop.ui.base.BasePage;
import org.openqa.selenium.By;

import static com.toolshop.utilities.helpers.ElementUtilities.*;
import static com.toolshop.utilities.helpers.ElementUtilities.setText;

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

    private static final By subjectErrorText = By.id("subject-error");
    private static final By messageErrorText = By.id("message-error");
    private static final By firstNameErrorText = By.id("first-name-error");
    private static final By lastNameErrorText = By.id("last-name-error");
    private static final By emailErrorText = By.id("email-error");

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

    public void setSubject(String subject){
        scrollToElement(subjectField);
        setText(subjectField,subject);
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



}
