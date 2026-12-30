package com.toolshop.utilities.helpers;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import static com.toolshop.utilities.helpers.ElementUtilities.getElement;

/**
 * Helpers for keyboard and mouse actions built with Selenium's {@link Actions} class.
 * <p>
 * Each method builds a new {@code Actions} chain on the shared driver and runs it right away.
 * Use these when {@link ElementUtilities} can't express the interaction, such as a drag or a
 * key chord.
 */
public final class ActionsUtilities extends UtilityDriver{

    /**
     * Creates a new action chain on the shared driver.
     *
     * @return a fresh {@link Actions} instance bound to {@link UtilityDriver#driver}
     */
    private static Actions act(){
        return new Actions(driver);
    }

    private ActionsUtilities() {
    }

    /**
     * Drags an element by a fixed offset from its current position.
     *
     * @param element the element to drag; must already be located
     * @param x the horizontal offset in pixels; positive moves right
     * @param y the vertical offset in pixels; positive moves down
     */
    public static void dragAndDropBy(WebElement element, int x, int y){
        act().dragAndDropBy(element, x, y).perform();
    }

    /**
     * Sends a key chord to the element found by {@code locator}.
     * <p>
     * The element is located with {@link ElementUtilities#getElement(By)}, so it waits up to
     * 10 seconds for visibility. The text is passed through {@link Keys#chord(CharSequence...)},
     * so a single key such as {@code Keys.BACK_SPACE} works as well as a string.
     *
     * @param locator the element to send keys to
     * @param text the characters or {@link Keys} to send
     */
    public static void sendCharSeqKeys(By locator, CharSequence text){
        act().sendKeys(getElement(locator), Keys.chord(text)).perform();
    }
}