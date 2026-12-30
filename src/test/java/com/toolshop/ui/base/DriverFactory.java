package com.toolshop.ui.base;

import com.toolshop.utilities.config.ConfigReader;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * Creates the WebDriver for UI tests based on configuration.
 * <p>
 * Configuration keys read from {@link ConfigReader}:
 * <ul>
 *   <li>{@code ui.browser}: {@code chrome} (default), {@code firefox}, or {@code edge}.
 *       Any unrecognized value falls back to Chrome.</li>
 *   <li>{@code ui.headless}: {@code true} to run without a visible window.</li>
 *   <li>{@code ui.window.size}: window size as {@code WIDTHxHEIGHT}, for example {@code 1920x1080}.</li>
 *   <li>{@code ui.timeout.pageload.seconds}: maximum time to wait for a page to load.</li>
 * </ul>
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    /**
     * Creates and configures a browser for one test.
     * <p>
     * Chooses the browser from {@code ui.browser}, adds the headless flag when
     * {@code ui.headless} is true, sets the page load timeout, and sets the window size.
     * <p>
     * <b>Note:</b> {@link #applyWindowSize(WebDriver)} applies the
     * value from {@code ui.window.size}.
     *
     * @return a configured driver that has not yet opened any page
     */
    public static WebDriver createDriver() {
        String browser = ConfigReader.get("ui.browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("ui.headless");
        WebDriver driver;

        switch (browser) {
            case "firefox":
                FirefoxOptions ffOptions = new FirefoxOptions();
                if (headless) {
                    ffOptions.addArguments("-headless");

                }
                driver = new FirefoxDriver(ffOptions);
                break;
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) {
                    edgeOptions.addArguments("--headless=new");

                }
                driver = new EdgeDriver(edgeOptions);
                break;
            case "chrome":
            default:
                ChromeOptions chOptions = new ChromeOptions();
                if (headless) {
                    chOptions.addArguments("--headless=new");

                }
                driver = new ChromeDriver(chOptions);
                break;
        }

        applyWindowSize(driver);

        driver.manage().timeouts()
//                .implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait")))
                .pageLoadTimeout(Duration.ofSeconds(ConfigReader.getInt("ui.timeout.pageload.seconds")));
        return driver;


    }

    /**
     * Sets the browser window size from {@code ui.window.size}.
     *
     * @param driver the browser whose window should be resized
     * @throws NumberFormatException if the configured value is not two integers separated by {@code x}
     * @throws ArrayIndexOutOfBoundsException if the configured value has no {@code x} separator
     */
    public static void applyWindowSize(WebDriver driver) {
        String size = ConfigReader.get("ui.window.size");          // e.g. "1920x1080"
        String[] parts = size.toLowerCase().split("x");
        int width = Integer.parseInt(parts[0].trim());
        int height = Integer.parseInt(parts[1].trim());
        driver.manage().window().setSize(new Dimension(width, height));
    }

}