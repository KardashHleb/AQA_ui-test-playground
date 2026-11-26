package com.example.aqa.pages;

import com.example.aqa.support.Elements;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScrollbarsPage {

    private static final String PATH = "/scrollbars";

    private static final By HIDING_BUTTON = By.id("hidingButton");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ScrollbarsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Scrollbars page")
    public ScrollbarsPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Scroll hiding button into view")
    public ScrollbarsPage scrollButtonIntoView() {
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(HIDING_BUTTON));
        Elements.scrollIntoCenter(driver, button);
        return this;
    }

    public boolean isButtonOnTop() {
        return Elements.isOnTopAtCenter(driver, driver.findElement(HIDING_BUTTON));
    }

    @Step("Click hiding button")
    public ScrollbarsPage clickButton() {
        wait.until(ExpectedConditions.elementToBeClickable(HIDING_BUTTON)).click();
        return this;
    }
}
