package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class VerifyTextPage {

    private static final String PATH = "/verifytext";

    /**
     * text() matches only direct text nodes and keeps extra spaces, so it would not find the element.
     * normalize-space(.) takes the whole descendant text and collapses whitespace.
     */
    private static final By WELCOME_TEXT =
            By.xpath("//span[normalize-space(.)='Welcome UserName!']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public VerifyTextPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Verify Text page")
    public VerifyTextPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    public String getWelcomeText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(WELCOME_TEXT)).getText();
    }
}
