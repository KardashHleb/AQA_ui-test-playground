package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AutoWaitPage {

    private static final String PATH = "/autowait";

    private static final By ELEMENT_TYPE = By.id("element-type");
    private static final By TARGET = By.id("target");
    private static final By STATUS = By.id("opstatus");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AutoWaitPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Open Auto Wait page")
    public AutoWaitPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Choose element type '{value}'")
    public AutoWaitPage chooseElementType(String value) {
        new Select(wait.until(ExpectedConditions.elementToBeClickable(ELEMENT_TYPE))).selectByValue(value);
        return this;
    }

    /** Checkbox ids: visible, enabled, editable, ontop, nonzero. */
    @Step("Uncheck '{checkboxId}'")
    public AutoWaitPage uncheck(String checkboxId) {
        WebElement checkbox = driver.findElement(By.id(checkboxId));
        if (checkbox.isSelected()) {
            checkbox.click();
        }
        return this;
    }

    @Step("Apply settings for {seconds} s")
    public AutoWaitPage apply(int seconds) {
        driver.findElement(By.id("applyButton" + seconds)).click();
        return this;
    }

    @Step("Wait until target button is clickable and click it")
    public AutoWaitPage clickTargetWhenReady() {
        wait.until(ExpectedConditions.elementToBeClickable(TARGET)).click();
        return this;
    }

    /** A read-only input is still "enabled" for Selenium, so readOnly is checked separately. */
    @Step("Wait until target input is editable and type '{text}'")
    public AutoWaitPage typeIntoTargetWhenReady(String text) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(TARGET));
        wait.until(d -> !Boolean.parseBoolean(input.getDomProperty("readOnly")));
        input.sendKeys(text, Keys.TAB);
        return this;
    }

    public boolean isTargetEnabled() {
        return driver.findElement(TARGET).isEnabled();
    }

    public String getStatus() {
        return driver.findElement(STATUS).getText();
    }

    public String waitForStatusContaining(String text) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(STATUS, text));
        return getStatus();
    }
}
