package com.example.aqa.tests;

import com.example.aqa.pages.ScrollbarsPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ScrollbarsTest extends BaseUiTest {

    @Test
    void buttonIsScrolledIntoViewAndClicked() {
        ScrollbarsPage page = new ScrollbarsPage(driver).open(BASE_URL);

        page.scrollButtonIntoView();

        assertTrue(page.isButtonOnTop(), "Button should be visible inside the scroll view");
        page.clickButton();
    }
}
