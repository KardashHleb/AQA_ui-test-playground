package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FramesPage {

    private static final String PATH = "/frames";

    private static final By PAGE_FRAME = By.cssSelector("iframe");
    private static final By NESTED_FRAME = By.cssSelector("iframe");

    private static final By OUTER_FRAME_LABEL =
            By.xpath("//div[contains(@class,'frame-label') and normalize-space()='Outer Frame (Level 1)']");
    private static final By INNER_FRAME_LABEL =
            By.xpath("//div[contains(@class,'frame-label') and normalize-space()='Inner Frame (Level 2)']");

    private static final By RESULT = By.id("result");

    private static final By EDIT_BUTTON = By.cssSelector("button[data-action='edit']");
    private static final By SUBMIT_BUTTON = By.xpath("//button[text()='Submit']");
    private static final By CLICK_ME_BUTTON = By.name("my-button");
    private static final By PRIMARY_BUTTON = By.xpath("//button[@class='btn-class']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public FramesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Frames page")
    public FramesPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click buttons in outer frame")
    public FramesPage clickButtonsInOuterFrame() {
        switchToOuterFrame();
        wait.until(ExpectedConditions.visibilityOfElementLocated(OUTER_FRAME_LABEL));
        clickAllButtons();
        return this;
    }

    @Step("Click buttons in inner frame")
    public FramesPage clickButtonsInInnerFrame() {
        switchToInnerFrame();
        wait.until(ExpectedConditions.visibilityOfElementLocated(INNER_FRAME_LABEL));
        clickAllButtons();
        return this;
    }

    private void switchToOuterFrame() {
        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(PAGE_FRAME));
    }

    private void switchToInnerFrame() {
        switchToOuterFrame();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(NESTED_FRAME));
    }

    private void clickAllButtons() {
        clickButton(EDIT_BUTTON, "Button pressed: Edit");
        clickButton(SUBMIT_BUTTON, "Button pressed: Submit");
        clickButton(CLICK_ME_BUTTON, "Button pressed: Click me");
        clickButton(PRIMARY_BUTTON, "Button pressed: Primary");
    }

    private void clickButton(By locator, String expectedResult) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        wait.until(ExpectedConditions.textToBe(RESULT, expectedResult));
    }
}
