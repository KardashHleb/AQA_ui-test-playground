package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProgressBarPage {

    private static final String PATH = "/progressbar";

    private static final By START_BUTTON = By.id("startButton");
    private static final By STOP_BUTTON = By.id("stopButton");
    private static final By PROGRESS_BAR = By.id("progressBar");
    private static final By RESULT = By.id("result");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ProgressBarPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Progress Bar page")
    public ProgressBarPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click Start")
    public ProgressBarPage clickStart() {
        wait.until(ExpectedConditions.elementToBeClickable(START_BUTTON)).click();
        return this;
    }

    /** The step delay is random (up to ~0.5 s per percent), so poll often and allow up to a minute. */
    @Step("Wait for progress to reach {target}%")
    public ProgressBarPage waitForProgress(int target) {
        new WebDriverWait(driver, Duration.ofSeconds(60))
                .pollingEvery(Duration.ofMillis(10))
                .until(d -> getProgress() >= target);
        return this;
    }

    @Step("Click Stop")
    public ProgressBarPage clickStop() {
        driver.findElement(STOP_BUTTON).click();
        return this;
    }

    public int getProgress() {
        return Integer.parseInt(driver.findElement(PROGRESS_BAR).getAttribute("aria-valuenow"));
    }

    public String getResultText() {
        return driver.findElement(RESULT).getText();
    }
}
