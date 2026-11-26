package com.example.aqa.tests;

import com.example.aqa.pages.AjaxDataPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static com.example.aqa.pages.AjaxDataPage.LOADED_LABEL_TEXT;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AjaxDataTest extends BaseUiTest {

    @Test
    void waitsForAjaxLabelAndClicksIt() {
        AjaxDataPage page = new AjaxDataPage(driver).open(BASE_URL);

        page.clickTriggerButton();

        assertEquals(LOADED_LABEL_TEXT, page.waitForLabelAndClick());
    }
}
