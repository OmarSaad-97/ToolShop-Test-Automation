package com.toolshop.utilities.helpers;

import org.openqa.selenium.WebDriver;

import java.util.Set;

public final class SwitchUtilities extends UtilityDriver{

    private static WebDriver.TargetLocator switchTo(){
        return driver.switchTo();
    }

    public static Set<String> getBeforeHandles(){
        Set<String> handles = driver.getWindowHandles();
        //System.out.println("Before Handles: " + handles);
        return handles;
    }


    public static void switchToNewWindow(Set<String> beforeHandles){
        //1.get current main window handle
        String currentHandle = driver.getWindowHandle();
        //System.out.println("Current Handle: " + currentHandle);

        //2.get all window handle
        Set<String> allHandles = driver.getWindowHandles();
       // System.out.println("All Handles: " + allHandles);
        //System.out.println("No. of opened windows: " + allHandles.size());

        for (String handle : allHandles) {
            if (!beforeHandles.contains(handle)) {
                //3.switch to new window using window handle
                //System.out.println("New Handle: " + handle);
                switchTo().window(handle);
                return;
            }

        }

    }


    public static void switchToNewWindowTitle(String expectedTitle){

        Set<String> allHandles = driver.getWindowHandles();
        //System.out.println("All Handles: " + allHandles);
        //System.out.println("No. of opened windows: " + allHandles.size());

        for (String handle : allHandles) {
            switchTo().window(handle);
            if (expectedTitle.equals(driver.getTitle())) {

                //System.out.println("Title: " + driver.getTitle());
                //System.out.println("Handle: " + driver.getWindowHandle());

                return;
            }

        }

    }


    public static String getAlertText(){
        return switchTo().alert().getText();
    }

    public static void acceptAlert(){
        switchTo().alert().accept();
    }

    public static void dismissAlert(){
        switchTo().alert().dismiss();
    }

    public static void sendAlertText(String text){
        switchTo().alert().sendKeys(text);
    }








}
