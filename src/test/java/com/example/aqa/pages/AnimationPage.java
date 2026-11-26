package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AnimationPage {

    private static final String PATH = "/animation";

    private static final By START_BUTTON = By.id("animationButton");
    private static final By MOVING_TARGET = By.id("movingTarget");
    private static final By STATUS = By.id("opstatus");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AnimationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Open Animated Button page")
    public AnimationPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Start animation")
    public AnimationPage startAnimation() {
        wait.until(ExpectedConditions.elementToBeClickable(START_BUTTON)).click();
        wait.until(ExpectedConditions.attributeContains(MOVING_TARGET, "class", "spin"));
        return this;
    }

    /** elementToBeClickable is not enough here: a spinning button is visible and enabled. */
    @Step("Wait for animation to finish")
    public AnimationPage waitForAnimationEnd() {
        wait.until(ExpectedConditions.not(
                ExpectedConditions.attributeContains(MOVING_TARGET, "class", "spin")));
        return this;
    }

    @Step("Click moving target")
    public AnimationPage clickMovingTarget() {
        wait.until(ExpectedConditions.elementToBeClickable(MOVING_TARGET)).click();
        return this;
    }

    public String getStatus() {
        return driver.findElement(STATUS).getText();
    }
}
