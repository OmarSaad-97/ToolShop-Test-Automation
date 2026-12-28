package com.toolshop.utilities.helpers;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import static com.toolshop.utilities.helpers.ElementUtilities.getElement;

public final class ActionsUtilities extends UtilityDriver{
    private static Actions act(){
        return new Actions(driver);
    }

    public static void dragAndDropBy(WebElement element, int x, int y){
        act().dragAndDropBy(element, x, y).perform();
    }

    public static void sendCharSeqKeys(By locator, CharSequence text){
        act().sendKeys(getElement(locator), Keys.chord(text)).perform();
    }
}
