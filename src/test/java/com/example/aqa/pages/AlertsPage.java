package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsPage {

    private static final String PATH = "/alerts";

    private static final By ALERT_BUTTON = By.id("alertButton");
    private static final By CONFIRM_BUTTON = By.id("confirmButton");
    private static final By PROMPT_BUTTON = By.id("promptButton");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Alerts page")
    public AlertsPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click Alert button")
    public AlertsPage clickAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(ALERT_BUTTON)).click();
        return this;
    }

    @Step("Click Confirm button")
    public AlertsPage clickConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_BUTTON)).click();
        return this;
    }

    @Step("Click Prompt button")
    public AlertsPage clickPrompt() {
        wait.until(ExpectedConditions.elementToBeClickable(PROMPT_BUTTON)).click();
        return this;
    }

    /** Accepts the next dialog and returns its text. */
    @Step("Accept dialog")
    public String acceptDialog() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    /** Types into the prompt, accepts it and returns the prompt text. */
    @Step("Answer prompt with '{answer}'")
    public String answerPrompt(String answer) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.sendKeys(answer);
        alert.accept();
        return text;
    }
}
