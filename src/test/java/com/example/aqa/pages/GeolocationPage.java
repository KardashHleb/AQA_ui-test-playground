package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GeolocationPage {

    private static final String PATH = "/geolocation";

    private static final By REQUEST_BUTTON = By.id("requestLocation");
    private static final By LOCATION = By.id("location");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public GeolocationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Open Geo Location page")
    public GeolocationPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Request location")
    public GeolocationPage requestLocation() {
        wait.until(ExpectedConditions.elementToBeClickable(REQUEST_BUTTON)).click();
        return this;
    }

    /** Waits until the label leaves the intermediate states and returns the final text. */
    public String waitForResult() {
        wait.until(d -> {
            String text = d.findElement(LOCATION).getText();
            return !text.equals("Not requested") && !text.equals("Requesting...");
        });
        return driver.findElement(LOCATION).getText();
    }
}
