package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NbspPage {

    private static final String PATH = "/nbsp";

    /** Looks like a normal space on screen, but the button text contains U+00A0. */
    public static final By BUTTON_WITH_REGULAR_SPACE = By.xpath("//button[text()='My Button']");
    public static final By BUTTON_WITH_NBSP = By.xpath("//button[text()='My Button']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public NbspPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Non-Breaking Space page")
    public NbspPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    public int count(By locator) {
        return driver.findElements(locator).size();
    }

    @Step("Click button found with non-breaking space")
    public NbspPage clickButton() {
        wait.until(ExpectedConditions.elementToBeClickable(BUTTON_WITH_NBSP)).click();
        return this;
    }
}
