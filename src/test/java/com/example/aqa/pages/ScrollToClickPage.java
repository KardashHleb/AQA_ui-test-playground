package com.example.aqa.pages;

import com.example.aqa.support.Elements;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScrollToClickPage {

    private static final String PATH = "/scrolltoclick";

    private static final By HOVER_ROW = By.id("targetRow4");
    private static final By HOVER_BUTTON = By.id("scrollTarget4");
    private static final By PROGRESS = By.id("progressText");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ScrollToClickPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Scroll to Click page")
    public ScrollToClickPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    /**
     * Cases 1-3: page scroll, container scroll and nested containers.
     * scrollIntoView scrolls every scrollable ancestor, so one call covers all three cases.
     */
    @Step("Scroll to button {number} and click it")
    public ScrollToClickPage scrollAndClick(int number) {
        By locator = By.id("scrollTarget" + number);
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        Elements.scrollIntoCenter(driver, button);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        return this;
    }

    /**
     * Case 4: the button is visibility:hidden until the row is hovered
     * (CSS rule ".hover-row:hover .hover-action { visibility: visible !important }").
     * The :hover state is lost as soon as the pointer leaves the row, for example when the real mouse
     * moves over the browser window during the run, so the hover is repeated until the button shows up.
     * Moving from the row to the button keeps the pointer inside the row, so the button stays visible.
     */
    @Step("Hover row and click revealed button")
    public ScrollToClickPage hoverAndClick() {
        WebElement row = wait.until(ExpectedConditions.presenceOfElementLocated(HOVER_ROW));
        Elements.scrollIntoCenter(driver, row);
        WebElement button = wait.until(d -> {
            new Actions(d).moveToElement(row).perform();
            WebElement candidate = d.findElement(HOVER_BUTTON);
            return candidate.isDisplayed() ? candidate : null;
        });
        new Actions(driver).moveToElement(button).click().perform();
        return this;
    }

    public String getButtonText(int number) {
        return driver.findElement(By.id("scrollTarget" + number)).getText();
    }

    public String getProgress() {
        return driver.findElement(PROGRESS).getText();
    }
}
