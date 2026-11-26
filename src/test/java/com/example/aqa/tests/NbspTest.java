package com.example.aqa.tests;

import com.example.aqa.pages.NbspPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static com.example.aqa.pages.NbspPage.BUTTON_WITH_NBSP;
import static com.example.aqa.pages.NbspPage.BUTTON_WITH_REGULAR_SPACE;
import static org.junit.jupiter.api.Assertions.assertEquals;

class NbspTest extends BaseUiTest {

    @Test
    void buttonIsFoundOnlyWithNonBreakingSpace() {
        NbspPage page = new NbspPage(driver).open(BASE_URL);

        assertEquals(0, page.count(BUTTON_WITH_REGULAR_SPACE), "Regular space should not match");
        assertEquals(1, page.count(BUTTON_WITH_NBSP), "Non-breaking space should match");
        page.clickButton();
    }
}
