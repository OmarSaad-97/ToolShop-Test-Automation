package com.toolshop.ui.base;

import org.openqa.selenium.WebDriver;

/**
 * Base class for all page objects.
 * <p>
 * Holds a single {@link WebDriver} in a static field so every page object can reach the
 * browser without passing it around. {@link BaseUiTest#setup()} sets this field before each test.
 * <p>
 * <b>Note:</b> because the field is static, all pages share one driver. Tests cannot run in
 * parallel within the same JVM without interfering with each other.
 */
public class BasePage {

    /**
     * The browser shared by all page objects. Set by {@link #setDriver(WebDriver)} and read
     * by subclasses. Pages use it directly, for example {@code driver.findElements(...)}.
     */
    public static WebDriver driver;

    /**
     * Stores the driver that all page objects will use.
     *
     * @param driver the active browser session created for the current test
     */
    public void setDriver(WebDriver driver) {
        BasePage.driver = driver;
    }
}