package com.example.aqa.support;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Small helpers for checks that plain WebDriver API does not cover.
 */
public final class Elements {

    private Elements() {
    }

    /** Scrolls every scrollable ancestor so that the element ends up in the middle of the view. */
    public static void scrollIntoCenter(WebDriver driver, WebElement element) {
        js(driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'center'});", element);
    }

    /** True when the element itself (or its child) is the topmost element at its center point. */
    public static boolean isOnTopAtCenter(WebDriver driver, WebElement element) {
        Object result = js(driver).executeScript(
                "const el = arguments[0];"
                        + "const r = el.getBoundingClientRect();"
                        + "if (r.width === 0 || r.height === 0) return false;"
                        + "const top = document.elementFromPoint(r.left + r.width / 2, r.top + r.height / 2);"
                        + "return top !== null && (top === el || el.contains(top));",
                element);
        return Boolean.TRUE.equals(result);
    }

    /** True when the element's box lies completely outside the page (e.g. left: -9999px). */
    public static boolean isOffscreen(WebDriver driver, WebElement element) {
        Object result = js(driver).executeScript(
                "const r = arguments[0].getBoundingClientRect();"
                        + "return r.right + window.scrollX <= 0 || r.bottom + window.scrollY <= 0;",
                element);
        return Boolean.TRUE.equals(result);
    }

    /** Select-all shortcut for the current OS: Cmd+A on macOS, Ctrl+A elsewhere. */
    public static String selectAllChord() {
        Keys modifier = System.getProperty("os.name").toLowerCase().contains("mac")
                ? Keys.COMMAND
                : Keys.CONTROL;
        return Keys.chord(modifier, "a");
    }

    private static JavascriptExecutor js(WebDriver driver) {
        return (JavascriptExecutor) driver;
    }
}
