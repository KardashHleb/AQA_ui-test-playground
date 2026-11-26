package com.example.aqa.pages;

import com.example.aqa.support.Elements;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class VisibilityPage {

    private static final String PATH = "/visibility";

    private static final By HIDE_BUTTON = By.id("hideButton");
    public static final By REMOVED_BUTTON = By.id("removedButton");
    public static final By ZERO_WIDTH_BUTTON = By.id("zeroWidthButton");
    public static final By OVERLAPPED_BUTTON = By.id("overlappedButton");
    public static final By TRANSPARENT_BUTTON = By.id("transparentButton");
    public static final By INVISIBLE_BUTTON = By.id("invisibleButton");
    public static final By NOT_DISPLAYED_BUTTON = By.id("notdisplayedButton");
    public static final By OFFSCREEN_BUTTON = By.id("offscreenButton");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public VisibilityPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Visibility page")
    public VisibilityPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click Hide")
    public VisibilityPage clickHide() {
        wait.until(ExpectedConditions.elementToBeClickable(HIDE_BUTTON)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(NOT_DISPLAYED_BUTTON));
        return this;
    }

    public boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    public boolean isDisplayed(By locator) {
        return driver.findElement(locator).isDisplayed();
    }

    public int getWidth(By locator) {
        return driver.findElement(locator).getRect().getWidth();
    }

    public boolean isOnTop(By locator) {
        return Elements.isOnTopAtCenter(driver, driver.findElement(locator));
    }

    public boolean isOffscreen(By locator) {
        WebElement element = driver.findElement(locator);
        return Elements.isOffscreen(driver, element);
    }
}
