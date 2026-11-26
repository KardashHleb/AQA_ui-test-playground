package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MouseOverPage {

    private static final String PATH = "/mouseover";

    private static final By CLICK_ME_LINK = By.xpath("//a[normalize-space()='Click me']");
    private static final By CLICK_COUNT = By.id("clickCount");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public MouseOverPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Mouse Over page")
    public MouseOverPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    /**
     * Hovering replaces the link with a new DOM node, so a reference found before the hover
     * becomes stale. The link is looked up again after the mouse is on it.
     */
    @Step("Click 'Click me' link {times} times")
    public MouseOverPage clickLink(int times) {
        new Actions(driver)
                .moveToElement(wait.until(ExpectedConditions.visibilityOfElementLocated(CLICK_ME_LINK)))
                .perform();
        for (int i = 0; i < times; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(CLICK_ME_LINK)).click();
        }
        return this;
    }

    public int getClickCount() {
        return Integer.parseInt(driver.findElement(CLICK_COUNT).getText().trim());
    }
}
