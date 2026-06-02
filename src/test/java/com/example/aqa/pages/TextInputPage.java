package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TextInputPage {

    private static final String PATH = "/textinput";

    private static final By NEW_BUTTON_NAME_INPUT = By.id("newButtonName");
    private static final By UPDATING_BUTTON = By.id("updatingButton");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public TextInputPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Text Input page")
    public TextInputPage open(String baseUrl) {        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Set new button name to '{name}'")
    public TextInputPage setNewButtonName(String name) {        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(NEW_BUTTON_NAME_INPUT));
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        new Actions(driver).sendKeys(input, name).perform();
        return this;
    }

    @Step("Click updating button")
    public TextInputPage clickUpdatingButton() {        wait.until(ExpectedConditions.elementToBeClickable(UPDATING_BUTTON)).click();
        return this;
    }

    public String getUpdatingButtonText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(UPDATING_BUTTON)).getText();
    }
}
