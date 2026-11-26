package com.example.aqa.pages;

import com.example.aqa.support.Elements;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ClearInputPage {

    private static final String PATH = "/clearinput";

    private static final By FIELDS = By.cssSelector(".clear-target");
    private static final By STATUS = By.id("opstatus");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ClearInputPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Clear Input page")
    public ClearInputPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    public List<WebElement> getFields() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(FIELDS));
    }

    /**
     * WebElement.clear() resets the value but does not fire the "input" event the status label
     * listens to, so the text is selected and deleted from the keyboard instead.
     * The same works for the contenteditable div.
     */
    @Step("Clear field")
    public ClearInputPage clear(WebElement field) {
        field.click();
        field.sendKeys(Elements.selectAllChord(), Keys.BACK_SPACE);
        return this;
    }

    public String getValue(WebElement field) {
        if ("div".equalsIgnoreCase(field.getTagName())) {
            return field.getText().trim();
        }
        return field.getDomProperty("value");
    }

    public String getStatus() {
        return driver.findElement(STATUS).getText();
    }
}
