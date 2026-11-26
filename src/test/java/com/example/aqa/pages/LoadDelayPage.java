package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoadDelayPage {

    private static final By LOAD_DELAY_LINK = By.linkText("Load Delay");
    private static final By DELAYED_BUTTON =
            By.xpath("//button[normalize-space()='Button Appearing After Delay']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoadDelayPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @Step("Open Home page and follow Load Delay link")
    public LoadDelayPage openFromHome(String baseUrl) {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.elementToBeClickable(LOAD_DELAY_LINK)).click();
        return this;
    }

    @Step("Click button appearing after delay")
    public LoadDelayPage clickDelayedButton() {
        wait.until(ExpectedConditions.elementToBeClickable(DELAYED_BUTTON)).click();
        return this;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
