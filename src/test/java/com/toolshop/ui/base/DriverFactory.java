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

public final class DriverFactory {

    private DriverFactory() {
    }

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
        driver.manage().window().maximize();
        driver.manage().window().setSize(new Dimension(1920, 1080));
        return driver;


    }

    public static void applyWindowSize(WebDriver driver) {
        String size = ConfigReader.get("ui.window.size");          // e.g. "1920x1080"
        String[] parts = size.toLowerCase().split("x");
        int width = Integer.parseInt(parts[0].trim());
        int height = Integer.parseInt(parts[1].trim());
        driver.manage().window().setSize(new Dimension(width, height));
    }

}