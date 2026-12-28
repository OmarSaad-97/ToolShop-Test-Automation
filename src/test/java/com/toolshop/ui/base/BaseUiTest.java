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

@ExtendWith(TestLogging.class)
public abstract class BaseUiTest {

    private WebDriver driver;
    protected BasePage basePage;
    protected HomePage homePage;


    @RegisterExtension
    ScreenshotOnFailure screenshotOnFailure = new ScreenshotOnFailure(() -> driver);

    @BeforeEach
    public void setup(){
        driver = DriverFactory.createDriver();
        driver.get(ConfigReader.get("ui.local.url"));
        setUtilityDriver(driver);

        basePage = new BasePage();
        basePage.setDriver(driver);
        homePage = new HomePage();

        switchToNewWindowTitle("Practice Software Testing - Toolshop - v5.0");
    }


    @AfterEach
    public void teardown() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }



}
