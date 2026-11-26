package com.example.aqa.tests;

import com.example.aqa.pages.LoadDelayPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LoadDelayTest extends BaseUiTest {

    @Test
    void waitsForPageLoadAndClicksButton() {
        LoadDelayPage page = new LoadDelayPage(driver).openFromHome(BASE_URL);

        page.clickDelayedButton();

        assertTrue(page.getCurrentUrl().endsWith("/loaddelay"), "Should be on Load Delay page");
    }
}
