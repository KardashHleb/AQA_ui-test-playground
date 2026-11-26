package com.example.aqa.tests;

import com.example.aqa.pages.AutoWaitPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class AutoWaitTest extends BaseUiTest {

    @Test
    void disabledButtonIsClickedOnceEnabledAgain() {
        AutoWaitPage page = new AutoWaitPage(driver).open(BASE_URL);

        page.chooseElementType("button")
                .uncheck("enabled")
                .apply(3);
        assertFalse(page.isTargetEnabled(), "Button should be disabled right after Apply");

        page.clickTargetWhenReady();

        page.waitForStatusContaining("clicked");
    }

    @Test
    void readOnlyInputIsFilledOnceEditableAgain() {
        String text = "typed after wait";

        AutoWaitPage page = new AutoWaitPage(driver).open(BASE_URL);
        page.chooseElementType("input")
                .uncheck("editable")
                .apply(3)
                .typeIntoTargetWhenReady(text);

        assertEquals("Text: " + text, page.waitForStatusContaining(text));
    }
}
