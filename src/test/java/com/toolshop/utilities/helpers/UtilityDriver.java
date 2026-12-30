package com.toolshop.utilities.helpers;

import org.openqa.selenium.WebDriver;

/**
 * Base class that holds the shared {@link WebDriver} for the utility helpers.
 * <p>
 * The driver is a static field, so every helper in the package uses the same browser.
 * {@code BaseUiTest.setup()} sets it before each test. Parallel test execution in one JVM is
 * not supported, because all tests would share this field.
 */
public abstract class UtilityDriver {

    /**
     * The browser shared by all utility helpers. Set through
     * {@link #setUtilityDriver(WebDriver)} and read by subclasses.
     */
    public static WebDriver driver;

    /**
     * Stores the driver that all utility helpers will use.
     *
     * @param driver the active browser session for the current test
     */
    public static void setUtilityDriver(WebDriver driver){
        UtilityDriver.driver = driver;
    }
}