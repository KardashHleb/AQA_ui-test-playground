package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.time.Duration;

public class UploadPage {

    private static final String PATH = "/upload";

    private static final By UPLOAD_FRAME = By.cssSelector("iframe[src*='upload']");
    // The input is hidden behind the "Browse files" label; sendKeys works on file inputs anyway
    private static final By FILE_INPUT = By.id("browse");
    private static final By FRAME_BODY = By.tagName("body");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public UploadPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open File Upload page")
    public UploadPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(UPLOAD_FRAME));
        return this;
    }

    @Step("Attach file via Browse files input")
    public UploadPage attachFile(Path file) {
        wait.until(ExpectedConditions.presenceOfElementLocated(FILE_INPUT))
                .sendKeys(file.toAbsolutePath().toString());
        return this;
    }

    public boolean waitForTextInFrame(String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(FRAME_BODY, text));
    }
}
