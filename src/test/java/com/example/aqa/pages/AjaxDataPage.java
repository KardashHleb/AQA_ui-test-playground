package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AjaxDataPage {

    public static final String LOADED_LABEL_TEXT = "Data loaded with AJAX get request.";

    private static final String PATH = "/ajax";

    private static final By TRIGGER_BUTTON = By.id("ajaxButton");
    private static final By LOADED_LABEL = By.cssSelector("#content p.bg-success");

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebDriverWait labelWait;

    public AjaxDataPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // The server answers in about 15 seconds
        this.labelWait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    @Step("Open AJAX Data page")
    public AjaxDataPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click button triggering AJAX request")
    public AjaxDataPage clickTriggerButton() {
        wait.until(ExpectedConditions.elementToBeClickable(TRIGGER_BUTTON)).click();
        return this;
    }

    @Step("Wait for loaded label and click it")
    public String waitForLabelAndClick() {
        var label = labelWait.until(ExpectedConditions.elementToBeClickable(LOADED_LABEL));
        String text = label.getText();
        label.click();
        return text;
    }
}
