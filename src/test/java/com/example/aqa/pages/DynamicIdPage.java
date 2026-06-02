package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicIdPage {

    private static final String PATH = "/dynamicid";

    private static final By DYNAMIC_ID_BUTTON =
            By.xpath("//button[normalize-space()='Button with Dynamic ID']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public DynamicIdPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Dynamic ID page")
    public DynamicIdPage open(String baseUrl) {        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click button with dynamic ID")
    public DynamicIdPage clickDynamicIdButton() {        wait.until(ExpectedConditions.elementToBeClickable(DYNAMIC_ID_BUTTON)).click();
        return this;
    }
}
