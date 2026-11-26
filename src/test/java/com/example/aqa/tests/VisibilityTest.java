package com.example.aqa.tests;

import com.example.aqa.pages.VisibilityPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static com.example.aqa.pages.VisibilityPage.INVISIBLE_BUTTON;
import static com.example.aqa.pages.VisibilityPage.NOT_DISPLAYED_BUTTON;
import static com.example.aqa.pages.VisibilityPage.OFFSCREEN_BUTTON;
import static com.example.aqa.pages.VisibilityPage.OVERLAPPED_BUTTON;
import static com.example.aqa.pages.VisibilityPage.REMOVED_BUTTON;
import static com.example.aqa.pages.VisibilityPage.TRANSPARENT_BUTTON;
import static com.example.aqa.pages.VisibilityPage.ZERO_WIDTH_BUTTON;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VisibilityTest extends BaseUiTest {

    @Test
    void buttonsAreHiddenInDifferentWays() {
        VisibilityPage page = new VisibilityPage(driver).open(BASE_URL);

        page.clickHide();

        assertAll(
                () -> assertFalse(page.isPresent(REMOVED_BUTTON), "Removed: should be gone from DOM"),
                () -> assertEquals(0, page.getWidth(ZERO_WIDTH_BUTTON), "Zero Width: width should be 0"),
                // isDisplayed() is true for an overlapped element, so the check looks at what is on top
                () -> assertFalse(page.isOnTop(OVERLAPPED_BUTTON), "Overlapped: should be covered"),
                () -> assertFalse(page.isDisplayed(TRANSPARENT_BUTTON), "Opacity 0: should not be displayed"),
                () -> assertFalse(page.isDisplayed(INVISIBLE_BUTTON), "Visibility Hidden: should not be displayed"),
                () -> assertFalse(page.isDisplayed(NOT_DISPLAYED_BUTTON), "Display None: should not be displayed"),
                // isDisplayed() is also true for an element moved off the page
                () -> assertTrue(page.isOffscreen(OFFSCREEN_BUTTON), "Offscreen: should be outside the page")
        );
    }
}
