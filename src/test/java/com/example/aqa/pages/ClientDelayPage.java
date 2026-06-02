package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ClientDelayPage {

    public static final String CLIENT_SIDE_LABEL_TEXT = "Data calculated on the client side.";

    private static final String PATH = "/clientdelay";

    private static final By TRIGGER_BUTTON = By.id("ajaxButton");
    private static final By CLIENT_SIDE_LABEL = By.cssSelector("p.bg-success");

    private static final Duration LABEL_WAIT_TIMEOUT = Duration.ofSeconds(20);

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebDriverWait labelWait;

    public ClientDelayPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.labelWait = new WebDriverWait(driver, LABEL_WAIT_TIMEOUT);
    }

    @Step("Open Client Side Delay page")
    public ClientDelayPage open(String baseUrl) {        driver.get(baseUrl + PATH);
        return this;
    }

    @Step("Click trigger button")
    public ClientDelayPage clickTriggerButton() {        wait.until(ExpectedConditions.elementToBeClickable(TRIGGER_BUTTON)).click();
        return this;
    }

    @Step("Click client side label")
    public ClientDelayPage clickClientSideLabel() {        WebElement label = labelWait.until(
                ExpectedConditions.elementToBeClickable(CLIENT_SIDE_LABEL));
        label.click();
        return this;
    }

    public String getClientSideLabelText() {
        return labelWait.until(ExpectedConditions.visibilityOfElementLocated(CLIENT_SIDE_LABEL))
                .getText();
    }
}
