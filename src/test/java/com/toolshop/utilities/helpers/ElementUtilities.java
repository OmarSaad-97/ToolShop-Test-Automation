package com.toolshop.utilities.helpers;

import com.toolshop.utilities.enums.ContactSubject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;


public final class ElementUtilities extends UtilityDriver{

    private static WebElement findElement(By locator){
        waitUntilVisible(locator,10);
        return driver.findElement(locator);
    }

    public static void clear(By locator){
        waitUntilVisible(locator,10);
        findElement(locator).clear();
    }

    public static void scrollToElement(By locator) {
        WebElement element = findElement(locator);
        new Actions(driver).scrollToElement(element).perform();
    }

    public static void click( By locator) {
        findElement(locator).click();
    }

    public static void doubleClick( By locator) {
        WebElement element = findElement(locator);
        new Actions(driver).doubleClick(element).perform();
    }

    public static void rightClick( By locator) {
        WebElement element = findElement(locator);
        new Actions(driver).contextClick(element).perform();
    }

    public static void setText( By locator, String text) {
        findElement(locator).clear();
        findElement(locator).sendKeys(text);
    }

    public static String getText( By locator) {
        return findElement(locator).getText();
    }

    public static String getAttribute( By locator, String attributeName) {
        return findElement(locator).getAttribute(attributeName);
    }

    public static String getTextColor( By locator) {
        return findElement(locator).getAttribute("color");
    }

    public static List<String> getList( By locator) {
        return driver.findElements(locator)
                .stream()
                .map(e -> e.getText().trim().toLowerCase())
                .collect(Collectors.toList());
    }

    public static WebElement getElement( By locator) {
        return findElement(locator);
    }

    public static String getURL() {
        return driver.getCurrentUrl();
    }

    public static void uploadFile(By locator,String path) {
        File filePath = new File(path);
        setText(locator, filePath.getAbsolutePath());
    }

    public static void closeWindow() {
        driver.close();
    }

    public static void selectDropdown (By locator, String value) {
        scrollToElement(locator);
       new Select(findElement(locator)).selectByValue(value);
    }

    public static String getDropdownText (By locator) {
        scrollToElement(locator);
        return new Select(findElement(locator))
                .getFirstSelectedOption()
                .getText()
                .trim();


    }


}
