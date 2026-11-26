package com.example.aqa.tests;

import com.example.aqa.pages.ScrollToClickPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScrollToClickTest extends BaseUiTest {

    @Test
    void allFourButtonsAreClicked() {
        ScrollToClickPage page = new ScrollToClickPage(driver).open(BASE_URL);

        page.scrollAndClick(1)
                .scrollAndClick(2)
                .scrollAndClick(3)
                .hoverAndClick();

        for (int i = 1; i <= 4; i++) {
            assertEquals("Clicked!", page.getButtonText(i), "Button " + i + " was not clicked");
        }
        assertEquals("All buttons clicked!", page.getProgress());
    }
}
