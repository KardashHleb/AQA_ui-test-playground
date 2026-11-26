package com.example.aqa.pages;

import com.example.aqa.support.Elements;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CssSelectorsPage {

    private static final String PATH = "/cssselectors";

    private static final By OUTER_HOST = By.cssSelector("css-outer-component");
    private static final By INNER_HOST = By.cssSelector("css-inner-component");
    private static final By DEEP_HOST = By.cssSelector("css-deep-component");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CssSelectorsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open CSS Selectors page")
    public CssSelectorsPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        wait.until(ExpectedConditions.presenceOfElementLocated(OUTER_HOST));
        return this;
    }

    public WebElement find(String css) {
        return driver.findElement(By.cssSelector(css));
    }

    public boolean isOffscreen(String css) {
        return Elements.isOffscreen(driver, find(css));
    }

    /** Level 1 is the outer component, level 3 the deepest one. Each level is a separate shadow root. */
    @Step("Get shadow root of level {level}")
    public SearchContext shadowRoot(int level) {
        SearchContext root = driver.findElement(OUTER_HOST).getShadowRoot();
        if (level >= 2) {
            root = root.findElement(INNER_HOST).getShadowRoot();
        }
        if (level >= 3) {
            root = root.findElement(DEEP_HOST).getShadowRoot();
        }
        return root;
    }
}
