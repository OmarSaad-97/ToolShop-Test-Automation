package com.toolshop.utilities.helpers;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Explicit waits for elements, alerts, and page states.
 * <p>
 * Each method blocks until its condition is met or the timeout expires. On timeout, the method
 * throws {@link org.openqa.selenium.TimeoutException}.
 */
public final class WaitUtilities extends UtilityDriver{


    /**
     * Waits until the element is visible in the page.
     *
     * @param locator how to find the element
     * @param seconds the maximum time to wait
     * @throws org.openqa.selenium.TimeoutException if the element is not visible in time
     */
    public static void waitUntilVisible(By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits until the element is clickable: visible and enabled.
     * <p>
     * The name says "enabled", but the underlying condition is stricter. It also requires the
     * element to be visible.
     *
     * @param locator how to find the element
     * @param seconds the maximum time to wait
     * @throws org.openqa.selenium.TimeoutException if the element is not clickable in time
     */
    public static void waitUntilClickable(By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Waits until a JavaScript alert is open.
     *
     * @param seconds the maximum time to wait
     * @throws org.openqa.selenium.TimeoutException if no alert opens in time
     */
    public static void waitAlertVisible(int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.alertIsPresent());
    }
}