package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DisabledInputPage {

    private static final String PATH = "/disabledinput";

    private static final By INPUT = By.id("inputField");
    private static final By ENABLE_BUTTON = By.id("enableButton");
    private static final By STATUS = By.id("opstatus");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public DisabledInputPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Open Disabled Input page")
    public DisabledInputPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click enable button")
    public DisabledInputPage clickEnableButton() {
        wait.until(ExpectedConditions.elementToBeClickable(ENABLE_BUTTON)).click();
        return this;
    }

    public boolean isInputEnabled() {
        return driver.findElement(INPUT).isEnabled();
    }

    /** elementToBeClickable also checks isEnabled(), so it waits for the field to be enabled. */
    @Step("Enter '{text}' as soon as the field is enabled")
    public DisabledInputPage enterTextWhenEnabled(String text) {
        wait.until(ExpectedConditions.elementToBeClickable(INPUT)).sendKeys(text, Keys.TAB);
        return this;
    }

    public String getStatus() {
        return driver.findElement(STATUS).getText();
    }
}
