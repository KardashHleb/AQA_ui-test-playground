package com.example.aqa.pages;

import com.example.aqa.support.Elements;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OverlappedPage {

    private static final String PATH = "/overlapped";

    private static final By NAME_INPUT = By.id("name");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public OverlappedPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Overlapped Element page")
    public OverlappedPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    /**
     * A grey block covers the lower part of the scroll container. The page clears the field
     * if its center is covered while typing, so the field is scrolled to the top of the container first.
     */
    @Step("Enter name '{name}'")
    public OverlappedPage enterName(String name) {
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(NAME_INPUT));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'start'});", input);
        if (!Elements.isOnTopAtCenter(driver, input)) {
            throw new IllegalStateException("Name input is still covered after scrolling");
        }
        input.sendKeys(name);
        return this;
    }

    public String getNameValue() {
        return driver.findElement(NAME_INPUT).getDomProperty("value");
    }
}
