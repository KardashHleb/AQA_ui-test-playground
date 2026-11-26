package com.example.aqa.tests;

import com.example.aqa.pages.MouseOverPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MouseOverTest extends BaseUiTest {

    @Test
    void clickCountGrowsByTwo() {
        MouseOverPage page = new MouseOverPage(driver).open(BASE_URL);

        page.clickLink(2);

        assertEquals(2, page.getClickCount());
    }
}
