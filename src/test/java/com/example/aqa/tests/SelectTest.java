package com.example.aqa.tests;

import com.example.aqa.pages.SelectPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.Select;

import static com.example.aqa.pages.SelectPage.CITY;
import static com.example.aqa.pages.SelectPage.COLORS;
import static com.example.aqa.pages.SelectPage.FRUITS;
import static com.example.aqa.pages.SelectPage.LANGUAGE;
import static com.example.aqa.pages.SelectPage.PRODUCT;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SelectTest extends BaseUiTest {

    @Test
    void singleSelectByTextAndByValue() {
        SelectPage page = new SelectPage(driver).open(BASE_URL);

        page.select(LANGUAGE).selectByVisibleText("Java");
        assertEquals("Selected: Java (value: java)", page.getStatus(LANGUAGE));

        page.select(PRODUCT).selectByValue("v3.0-beta");
        assertEquals("Selected: Release 3.0 Beta (value: v3.0-beta)", page.getStatus(PRODUCT));
    }

    @Test
    void optionWithNonBreakingSpaceIsSelected() {
        SelectPage page = new SelectPage(driver).open(BASE_URL);

        // The option text is "Salt Lake City"; the regex helper normalizes it before matching
        assertEquals(1, page.selectByRegex(CITY, "Salt Lake City"));

        assertEquals("Selected: Salt Lake City (value: slc)", page.getStatus(CITY));
    }

    @Test
    void multiSelectAddAndRemove() {
        SelectPage page = new SelectPage(driver).open(BASE_URL);

        Select colors = page.select(COLORS);
        colors.selectByVisibleText("Red");
        colors.selectByVisibleText("Blue");
        colors.selectByVisibleText("Orange");
        colors.deselectByVisibleText("Red");
        assertEquals("Selected: Blue, Orange", page.getStatus(COLORS));

        Select fruits = page.select(FRUITS);
        fruits.deselectByValue("cherry");
        fruits.selectByValue("fig");
        assertEquals("Selected: Apple, Fig, Grape", page.getStatus(FRUITS));
    }

    @Test
    void optionsAreSelectedByRegex() {
        SelectPage page = new SelectPage(driver).open(BASE_URL);

        assertEquals(1, page.selectByRegex(PRODUCT, "Release 2\\.\\d"));
        assertEquals("Selected: Release 2.0 (value: v2.0)", page.getStatus(PRODUCT));

        assertEquals(2, page.selectByRegex(COLORS, "G.*|P.*"));
        assertEquals("Selected: Green, Purple", page.getStatus(COLORS));
    }
}
