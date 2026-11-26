package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShadowDomPage {

    private static final String PATH = "/shadowdom";

    private static final By HOST = By.cssSelector("guid-generator");
    // Inside a shadow root only CSS selectors are supported, XPath does not work there
    private static final By EDIT_FIELD = By.cssSelector("#editField");
    private static final By GENERATE_BUTTON = By.cssSelector("#buttonGenerate");
    private static final By COPY_BUTTON = By.cssSelector("#buttonCopy");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ShadowDomPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Shadow DOM page")
    public ShadowDomPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    private SearchContext shadowRoot() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(HOST)).getShadowRoot();
    }

    @Step("Click generate button")
    public ShadowDomPage clickGenerate() {
        shadowRoot().findElement(GENERATE_BUTTON).click();
        return this;
    }

    @Step("Click copy button")
    public ShadowDomPage clickCopy() {
        shadowRoot().findElement(COPY_BUTTON).click();
        return this;
    }

    public String getGuid() {
        return shadowRoot().findElement(EDIT_FIELD).getDomProperty("value");
    }
}
