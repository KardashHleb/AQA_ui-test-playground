package com.example.aqa.tests;

import com.example.aqa.pages.OverlappedPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OverlappedTest extends BaseUiTest {

    @Test
    void textIsEnteredIntoPartiallyCoveredField() {
        String name = "Test Name";

        OverlappedPage page = new OverlappedPage(driver).open(BASE_URL);
        page.enterName(name);

        assertEquals(name, page.getNameValue());
    }
}
