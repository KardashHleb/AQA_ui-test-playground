package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ClickPage {

    private static final String PATH = "/click";

    private static final By BAD_BUTTON = By.id("badButton");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ClickPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Click page")
    public ClickPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    /**
     * The page ignores synthetic DOM clicks (screenX == 0), so a JS click would not work.
     * WebDriver click emulates a real mouse click.
     */
    @Step("Click button that ignores DOM click event")
    public ClickPage clickBadButton() {
        wait.until(ExpectedConditions.elementToBeClickable(BAD_BUTTON)).click();
        return this;
    }

    public boolean isButtonGreen() {
        return wait.until(ExpectedConditions.attributeContains(BAD_BUTTON, "class", "btn-success"));
    }
}
