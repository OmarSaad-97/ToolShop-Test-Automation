package com.toolshop.utilities.helpers;

import org.openqa.selenium.WebDriver;

import java.util.Set;

/**
 * Helpers for moving between browser windows and handling JavaScript alerts.
 * <p>
 * Window helpers switch the shared driver's focus. The methods don't fail when no matching
 * window is found; the calling test should check the page afterward.
 */
public final class SwitchUtilities extends UtilityDriver{

    /**
     * Returns the driver's target locator, used to switch windows or to reach an alert.
     *
     * @return the {@link WebDriver.TargetLocator} for the shared driver
     */
    private static WebDriver.TargetLocator switchTo(){
        return driver.switchTo();
    }

    /**
     * Records the handles of all open windows. Call this before an action that opens a new
     * window, then pass the result to {@link #switchToNewWindow(Set)}.
     *
     * @return the set of window handles open right now
     */
    public static Set<String> getBeforeHandles(){
        Set<String> handles = driver.getWindowHandles();
        return handles;
    }


    /**
     * Switches to the first window that was not open when {@code beforeHandles} was captured.
     * <p>
     * If no new window exists, the method returns without changing focus.
     *
     * @param beforeHandles the handles captured by {@link #getBeforeHandles()} before the action
     */
    public static void switchToNewWindow(Set<String> beforeHandles){
        //1.get current main window handle
        String currentHandle = driver.getWindowHandle();

        //2.get all window handle
        Set<String> allHandles = driver.getWindowHandles();

        for (String handle : allHandles) {
            if (!beforeHandles.contains(handle)) {
                //3.switch to new window using window handle
                switchTo().window(handle);
                return;
            }

        }

    }


    /**
     * Switches to the window whose title matches {@code expectedTitle}.
     * <p>
     * Tries each open window in turn. If none matches, the method returns with focus on the
     * last window it tried, so callers should check the title themselves.
     *
     * @param expectedTitle the exact window title, such as
     *                      {@code "Practice Software Testing - Toolshop - v5.0"}
     */
    public static void switchToNewWindowTitle(String expectedTitle){

        Set<String> allHandles = driver.getWindowHandles();

        for (String handle : allHandles) {
            switchTo().window(handle);
            if (expectedTitle.equals(driver.getTitle())) {
                return;
            }

        }

    }


    /**
     * Returns the text of the open JavaScript alert.
     *
     * @return the alert message
     * @throws org.openqa.selenium.NoAlertPresentException if no alert is open
     */
    public static String getAlertText(){
        return switchTo().alert().getText();
    }

    /**
     * Clicks OK on the open JavaScript alert.
     *
     * @throws org.openqa.selenium.NoAlertPresentException if no alert is open
     */
    public static void acceptAlert(){
        switchTo().alert().accept();
    }

    /**
     * Clicks Cancel on the open JavaScript alert.
     *
     * @throws org.openqa.selenium.NoAlertPresentException if no alert is open
     */
    public static void dismissAlert(){
        switchTo().alert().dismiss();
    }

    /**
     * Types text into the open JavaScript prompt.
     *
     * @param text the text to type into the prompt
     * @throws org.openqa.selenium.NoAlertPresentException if no alert is open
     */
    public static void sendAlertText(String text){
        switchTo().alert().sendKeys(text);
    }








}