package com.example.aqa.tests;

import com.example.aqa.pages.HiddenLayersPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.ElementClickInterceptedException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HiddenLayersTest extends BaseUiTest {

    @Test
    void greenButtonCannotBeClickedTwice() {
        HiddenLayersPage page = new HiddenLayersPage(driver).open(BASE_URL);

        page.clickGreenButton();
        assertTrue(page.isBlueButtonDisplayed(), "Blue button should cover the green one");

        // The green button is still "displayed" for Selenium, but the blue layer is on top of it
        assertThrows(ElementClickInterceptedException.class, page::clickGreenButton);
        assertFalse(page.isWarningShown(), "Second click must not reach the green button");
    }
}
