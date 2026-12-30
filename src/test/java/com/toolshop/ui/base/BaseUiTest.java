package com.toolshop.ui.base;

import com.toolshop.ui.pages.HomePage;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.logging.TestLogging;
import com.toolshop.utilities.screenshot.ScreenshotOnFailure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;

import static com.toolshop.utilities.helpers.SwitchUtilities.switchToNewWindowTitle;
import static com.toolshop.utilities.helpers.UtilityDriver.setUtilityDriver;

/**
 * Abstract base class for all UI test classes.
 * <p>
 * Each test gets a fresh browser that is opened at the URL from {@code ui.local.url}
 * and closed afterward. Subclasses inherit the {@link #homePage} field as the starting
 * point for each test.
 * <p>
 * Lifecycle for each test method:
 * <ol>
 *   <li>{@link #setup()} creates the driver, opens the app, and switches to the app window.</li>
 *   <li>The test runs.</li>
 *   <li>{@link #teardown()} waits 2 seconds, then quits the driver.</li>
 * </ol>
 * The {@link TestLogging} extension logs test start and end. {@link ScreenshotOnFailure}
 * captures a screenshot when a test fails.
 */
@ExtendWith(TestLogging.class)
public abstract class BaseUiTest {

    /** The browser for the current test. Created in {@link #setup()} and quit in {@link #teardown()}. */
    private WebDriver driver;

    /** Base page reference. Its only purpose is to pass {@link #driver} to {@link BasePage#setDriver(WebDriver)}. */
    protected BasePage basePage;

    /** Home page at the start of each test. Tests navigate from here. */
    protected HomePage homePage;

    /**
     * Takes a screenshot when a test fails. The lambda reads {@link #driver} when the failure
     * occurs, so it always uses the driver for the current test.
     */
    @RegisterExtension
    ScreenshotOnFailure screenshotOnFailure = new ScreenshotOnFailure(() -> driver);

    /**
     * Prepares the browser before each test.
     * <p>
     * Creates the driver, opens the URL from {@code ui.local.url}, registers the driver with
     * {@link BasePage} and the utility helpers, creates {@link #homePage}, and switches to the
     * window titled "Practice Software Testing - Toolshop - v5.0".
     */
    @BeforeEach
    public void setup() {
        driver = DriverFactory.createDriver();
        driver.get(ConfigReader.get("ui.local.url"));
        setUtilityDriver(driver);

        basePage = new BasePage();
        basePage.setDriver(driver);
        homePage = new HomePage();

        switchToNewWindowTitle("Practice Software Testing - Toolshop - v5.0");
    }

    /**
     * Closes the browser after each test.
     * <p>
     * Sleeps for 2 seconds before quitting. This pause is useful when watching a test run,
     * but it adds 2 seconds to every test and can be removed for faster runs.
     *
     * @throws InterruptedException if the thread is interrupted during the pause
     */
    @AfterEach
    public void teardown() throws InterruptedException {
        //Thread.sleep(2000);
        driver.quit();
    }
}