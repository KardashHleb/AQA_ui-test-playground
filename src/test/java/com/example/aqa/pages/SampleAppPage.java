package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SampleAppPage {

    private static final String PATH = "/sampleapp";

    private static final By USER_NAME = By.name("UserName");
    private static final By PASSWORD = By.name("Password");
    private static final By LOGIN_BUTTON = By.id("login");
    private static final By LOGIN_STATUS = By.id("loginstatus");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SampleAppPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Sample App page")
    public SampleAppPage open(String baseUrl) {        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Login as '{userName}'")
    public SampleAppPage login(String userName, String password) {        wait.until(ExpectedConditions.visibilityOfElementLocated(USER_NAME)).sendKeys(userName);
        driver.findElement(PASSWORD).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
        return this;
    }

    public String getLoginStatusText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_STATUS)).getText();
    }
}
