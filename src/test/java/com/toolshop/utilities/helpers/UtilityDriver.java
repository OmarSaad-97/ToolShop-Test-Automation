package com.toolshop.utilities.helpers;

import org.openqa.selenium.WebDriver;

public abstract class UtilityDriver {
    public static WebDriver driver;

    public static void setUtilityDriver(WebDriver driver){
        UtilityDriver.driver = driver;
    }
}
