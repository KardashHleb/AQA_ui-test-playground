package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HiddenLayersPage {

    private static final String PATH = "/hiddenlayers";

    private static final By GREEN_BUTTON = By.id("greenButton");
    private static final By BLUE_BUTTON = By.id("blueButton");
    private static final By WARNING = By.cssSelector("p.bg-warning");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public HiddenLayersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Hidden Layers page")
    public HiddenLayersPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click green button")
    public HiddenLayersPage clickGreenButton() {
        wait.until(ExpectedConditions.elementToBeClickable(GREEN_BUTTON)).click();
        return this;
    }

    public boolean isBlueButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(BLUE_BUTTON)).isDisplayed();
    }

    public boolean isWarningShown() {
        return !driver.findElements(WARNING).isEmpty();
    }
}
