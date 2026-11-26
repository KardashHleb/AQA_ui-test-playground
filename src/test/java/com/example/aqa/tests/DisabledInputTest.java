package com.example.aqa.tests;

import com.example.aqa.pages.DisabledInputPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class DisabledInputTest extends BaseUiTest {

    @Test
    void textIsEnteredAfterFieldBecomesEnabled() {
        String text = "Hello";

        DisabledInputPage page = new DisabledInputPage(driver).open(BASE_URL);
        page.clickEnableButton();
        assertFalse(page.isInputEnabled(), "Field should be disabled right after the click");

        page.enterTextWhenEnabled(text);

        assertEquals("Value changed to: " + text, page.getStatus());
    }
}
