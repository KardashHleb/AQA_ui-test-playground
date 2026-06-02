package com.example.aqa.support;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.PrintWriter;
import java.io.StringWriter;

final class AllureAttachments {

    private AllureAttachments() {
    }

    static void attachScreenshot(WebDriver driver, String name) {
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            return;
        }
        byte[] screenshot = screenshotDriver.getScreenshotAs(OutputType.BYTES);
        Allure.getLifecycle().addAttachment(name, "image/png", "png", screenshot);
    }

    static void attachBrowserInfo(WebDriver driver) {
        String info = "URL: " + driver.getCurrentUrl() + System.lineSeparator()
                + "Title: " + driver.getTitle();
        Allure.addAttachment("Browser state", "text/plain", info);
    }

    static void attachError(Throwable throwable) {
        StringWriter writer = new StringWriter();
        throwable.printStackTrace(new PrintWriter(writer));
        String body = throwable.getClass().getName() + ": " + throwable.getMessage()
                + System.lineSeparator()
                + System.lineSeparator()
                + writer;
        Allure.addAttachment("Error details", "text/plain", body);
    }
}
