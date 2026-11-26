package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ClassAttrPage {

    private static final String PATH = "/classattr";

    // The class attribute holds several classes, so an exact @class match would not work
    private static final By PRIMARY_BUTTON = By.xpath(
            "//button[contains(concat(' ', normalize-space(@class), ' '), ' btn-primary ')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ClassAttrPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Class Attribute page")
    public ClassAttrPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click primary button")
    public ClassAttrPage clickPrimaryButton() {
        wait.until(ExpectedConditions.elementToBeClickable(PRIMARY_BUTTON)).click();
        return this;
    }

    @Step("Accept alert")
    public String acceptAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }
}
