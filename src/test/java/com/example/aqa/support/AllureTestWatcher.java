package com.example.aqa.support;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class AllureTestWatcher implements TestWatcher {

    private static final Logger log = LoggerFactory.getLogger(AllureTestWatcher.class);

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        String testName = context.getDisplayName();
        log.error("Test failed: {} — {}: {}", testName, cause.getClass().getSimpleName(), cause.getMessage());

        findDriver(context).ifPresent(driver -> {
            AllureAttachments.attachBrowserInfo(driver);
            AllureAttachments.attachScreenshot(driver, "Screenshot on failure");
        });
        AllureAttachments.attachError(cause);
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        log.info("Test passed: {}", context.getDisplayName());
    }

    private Optional<WebDriver> findDriver(ExtensionContext context) {
        return context.getTestInstance()
                .filter(BaseUiTest.class::isInstance)
                .map(BaseUiTest.class::cast)
                .map(test -> test.driver)
                .filter(driver -> driver != null);
    }
}
