package com.toolshop.utilities.helpers;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

import static com.toolshop.utilities.helpers.WaitUtilities.waitUntilVisible;

/**
 * Element-level helpers for finding, reading, and changing page elements.
 * <p>
 * Most methods take a {@link By} locator and wait for the element to be visible before acting.
 * Lookups that fail to find a visible element throw {@link TimeoutException} after 10 seconds
 * (or the timeout the method sets). Methods don't return {@code null} or empty results to signal
 * a missing element.
 */
public final class ElementUtilities extends UtilityDriver{

    /**
     * Waits up to 10 seconds for the element to be visible, then returns it.
     *
     * @param locator how to find the element
     * @return the visible element
     * @throws TimeoutException if no visible element matches within 10 seconds
     */
    private static WebElement findElement(By locator){
        waitUntilVisible(locator,10);
        return driver.findElement(locator);
    }

    /**
     * Waits up to 10 seconds for the first matching element to be visible, then returns all
     * matches.
     * <p>
     * The wait is on the first match only, so later matches may still be hidden.
     *
     * @param locator how to find the elements
     * @return every element that matches the locator
     * @throws TimeoutException if no visible element matches within 10 seconds
     */
    public static List<WebElement> findElements(By locator){
        waitUntilVisible(locator,10);
        return driver.findElements(locator);
    }

    /**
     * Clears the text of the element after waiting up to 10 seconds for it to be visible.
     *
     * @param locator how to find the element
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static void clear(By locator){
        waitUntilVisible(locator,10);
        findElement(locator).clear();
    }

    /**
     * Scrolls the page until the element is in view.
     *
     * @param locator how to find the element
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static void scrollToElement(By locator) {
        WebElement element = findElement(locator);
        new Actions(driver).scrollToElement(element).perform();
    }

    /**
     * Clicks the element after waiting up to 10 seconds for it to be visible.
     *
     * @param locator how to find the element
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static void click( By locator) {
        findElement(locator).click();
    }

    /**
     * Double-clicks the element using {@link Actions}.
     *
     * @param locator how to find the element
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static void doubleClick( By locator) {
        WebElement element = findElement(locator);
        new Actions(driver).doubleClick(element).perform();
    }

    /**
     * Opens the context menu on the element using a right click.
     *
     * @param locator how to find the element
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static void rightClick( By locator) {
        WebElement element = findElement(locator);
        new Actions(driver).contextClick(element).perform();
    }

    /**
     * Replaces the element's text with the given value.
     * <p>
     * Clears the field and then types the value. Each step waits for visibility separately.
     * Works for text inputs; use {@link #uploadFile(By, String)} for file inputs.
     *
     * @param locator how to find the element
     * @param text the text to type
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static void setText( By locator, String text) {
        findElement(locator).clear();
        findElement(locator).sendKeys(text);
    }

    /**
     * Returns the visible text of the element.
     * <p>
     * Returns an empty string for {@code <input>} elements, whose value is an attribute. Use
     * {@link #getAttribute(By, String)} with {@code "value"} for those.
     *
     * @param locator how to find the element
     * @return the rendered text, trimmed by Selenium
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static String getText( By locator) {
        return findElement(locator).getText();
    }

    /**
     * Returns the value of an attribute on the element.
     *
     * @param locator how to find the element
     * @param attributeName the attribute to read, such as {@code "value"} or {@code "class"}
     * @return the attribute value, or {@code null} if the attribute is absent
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static String getAttribute( By locator, String attributeName) {
        return findElement(locator).getAttribute(attributeName);
    }

    /**
     * Reads the {@code color} attribute of the element.
     * <p>
     * This reads an HTML attribute named {@code color}, which most elements don't have. It
     * doesn't return the computed CSS colour. Use {@code getCssValue("color")} for that.
     *
     * @param locator how to find the element
     * @return the {@code color} attribute, or {@code null} if absent
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static String getTextColor( By locator) {
        return findElement(locator).getAttribute("color");
    }

    /**
     * Returns the text of every element that matches the locator, lowercased and trimmed.
     * <p>
     * Unlike the other methods, this does not wait for visibility. It returns whatever matches
     * at the moment of the call, and an empty list if nothing matches.
     *
     * @param locator how to find the elements
     * @return the normalized text of each match, in page order
     */
    public static List<String> getList( By locator) {
        return driver.findElements(locator)
                .stream()
                .map(e -> e.getText().trim().toLowerCase())
                .collect(Collectors.toList());
    }

    /**
     * Returns the element after waiting for it to be visible.
     *
     * @param locator how to find the element
     * @return the visible element
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static WebElement getElement( By locator) {
        return findElement(locator);
    }

    /**
     * Returns the URL of the current page.
     *
     * @return the current URL as reported by the browser
     */
    public static String getURL() {
        return driver.getCurrentUrl();
    }

    /**
     * Sends a file path to a file input.
     * <p>
     * Resolves {@code path} to an absolute path and types it into the input. The input must be
     * a file input and visible. The path must exist on the machine running the tests.
     *
     * @param locator how to find the file input
     * @param path the file path, relative or absolute
     * @throws TimeoutException if the input is not visible within 10 seconds
     */
    public static void uploadFile(By locator,String path) {
        File filePath = new File(path);
        setText(locator, filePath.getAbsolutePath());
    }

    /**
     * Closes the current browser window. Does not quit the driver or close other windows.
     */
    public static void closeWindow() {
        driver.close();
    }

    /**
     * Selects a dropdown option by its {@code value} attribute.
     * <p>
     * Scrolls to the dropdown first. The option's value must match exactly. The visible label
     * is not used.
     *
     * @param locator how to find the {@code <select>} element
     * @param value the {@code value} attribute of the option, such as {@code "DE"}
     * @throws TimeoutException if the dropdown is not visible within 10 seconds
     * @throws org.openqa.selenium.NoSuchElementException if no option has that value
     */
    public static void selectDropdown (By locator, String value) {
        scrollToElement(locator);
        new Select(findElement(locator)).selectByValue(value);
    }

    /**
     * Selects a dropdown option by its visible label.
     * <p>
     * Waits up to 2 seconds for the dropdown to be visible, scrolls to it, and selects the option
     * whose text matches {@code value}. Matching is exact, including case and spacing.
     *
     * @param locator how to find the {@code <select>} element
     * @param value the visible label of the option, such as {@code "Germany"}
     * @throws TimeoutException if the dropdown is not visible within 2 seconds
     * @throws org.openqa.selenium.NoSuchElementException if no option has that label
     */
    public static void selectDropdownByVisibleText (By locator, String value) {
        waitUntilVisible(locator, 2);
        scrollToElement(locator);
        new Select(findElement(locator)).selectByVisibleText(value);
    }

    /**
     * Returns the visible label of the selected option in a dropdown.
     *
     * @param locator how to find the {@code <select>} element
     * @return the trimmed label of the first selected option
     * @throws TimeoutException if the dropdown is not visible within 10 seconds
     * @throws org.openqa.selenium.NoSuchElementException if no option is selected
     */
    public static String getDropdownText (By locator) {
        scrollToElement(locator);
        return new Select(findElement(locator))
                .getFirstSelectedOption()
                .getText()
                .trim();


    }

    /**
     * Checks whether a visible element matches the locator.
     * <p>
     * <b>Warning:</b> this method waits up to 10 seconds for visibility before checking. If the
     * element never becomes visible, it throws {@link TimeoutException} rather than returning
     * {@code false}. The return value is only {@code false} in the rare case where the element is
     * visible during the wait and then hidden before the check.
     *
     * @param locator how to find the element
     * @return {@code true} if a displayed match exists
     * @throws TimeoutException if no visible element matches within 10 seconds
     */
    public static boolean isLoaded(By locator) {
        try{
            waitUntilVisible(locator,10);
            return findElements(locator).stream().anyMatch(WebElement::isDisplayed);
        } catch (TimeoutException e) {
            return false;
            }
    }

    /**
     * Checks whether the element is enabled.
     * <p>
     * Waits up to 10 seconds for the element to be visible first. A visible but disabled button
     * returns {@code false}. A hidden button throws {@link TimeoutException}.
     *
     * @param locator how to find the element
     * @return {@code true} if the element is enabled
     * @throws TimeoutException if the element is not visible within 10 seconds
     */
    public static boolean isEnabled(By locator) {
        try{
            waitUntilVisible(locator,10);
            return findElement(locator).isEnabled();
        } catch (TimeoutException e) {
            return false;
        }
    }




}