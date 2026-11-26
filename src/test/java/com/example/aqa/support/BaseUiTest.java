package com.example.aqa.support;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ExtendWith(AllureTestWatcher.class)
public abstract class BaseUiTest {

    private static final Logger log = LoggerFactory.getLogger(BaseUiTest.class);

    protected static final String BASE_URL = "http://www.uitestingplayground.com";

    protected WebDriver driver;

    @BeforeEach
    void setUpDriver() {
        log.info("Starting Chrome WebDriver");
        ChromeOptions options = new ChromeOptions();
        // uitestingplayground.com is http-only; without this Chrome may show
        // the "site doesn't support a secure connection" page instead of the test page
        options.addArguments("--disable-features=HttpsUpgrades,HttpsFirstBalancedModeAutoEnable");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDownDriver() {
        if (driver != null) {
            driver.quit();
            log.info("Chrome WebDriver stopped");
        }
    }
}