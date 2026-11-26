package com.example.aqa.tests;

import com.example.aqa.pages.CssSelectorsPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CssSelectorsTest extends BaseUiTest {

    @Test
    void elementsAreFoundWithDifferentSelectorTypes() {
        CssSelectorsPage page = new CssSelectorsPage(driver).open(BASE_URL);

        assertAll(
                // id
                () -> assertEquals("Primary Button", page.find("#primary-btn").getText()),
                // several classes on one element
                () -> assertEquals("Third", page.find(".css-btn.highlight").getText()),
                // attribute equals / starts with
                () -> assertEquals("Email", page.find("[data-testid='email-input']").getDomAttribute("placeholder")),
                () -> assertEquals("External Link", page.find("a[href^='https://']").getText()),
                () -> assertEquals("Inactive", page.find("[data-status='inactive']").getText()),
                // descendant, adjacent sibling and general sibling
                () -> assertEquals("Item 2 (special)", page.find("#combo-container .combo-item.special").getText()),
                () -> assertEquals("Second paragraph (adjacent sibling)", page.find(".first-para + p").getText()),
                () -> assertEquals("Following span (general sibling)", page.find(".first-para ~ span").getText()),
                // nth-child
                () -> assertEquals("Row 3, Cell 2",
                        page.find("#selector-table tr:nth-child(3) td:nth-child(2)").getText())
        );
    }

    @Test
    void visibilityOfElementsIsDetected() {
        CssSelectorsPage page = new CssSelectorsPage(driver).open(BASE_URL);

        assertAll(
                () -> assertTrue(page.find("#visible-btn").isDisplayed(), "visible-btn"),
                () -> assertFalse(page.find("#hidden-display").isDisplayed(), "display:none"),
                () -> assertFalse(page.find("#hidden-visibility").isDisplayed(), "visibility:hidden"),
                () -> assertFalse(page.find("#hidden-overflow").isDisplayed(), "zero-size parent"),
                () -> assertFalse(page.find("#hidden-opacity").isDisplayed(), "opacity:0"),
                // Selenium reports an element moved off the page as displayed, so its position is checked
                () -> assertTrue(page.isOffscreen("#hidden-offscreen"), "offscreen")
        );
    }

    @Test
    void elementsAreFoundThroughNestedShadowDom() {
        CssSelectorsPage page = new CssSelectorsPage(driver).open(BASE_URL);

        for (int level = 1; level <= 3; level++) {
            SearchContext root = page.shadowRoot(level);

            WebElement button = root.findElement(By.cssSelector("#shadow-btn-l" + level));
            assertEquals(String.valueOf(level), button.getDomAttribute("data-level"));

            WebElement input = root.findElement(By.cssSelector("#shadow-input-l" + level));
            String text = "level " + level;
            input.sendKeys(text);
            assertEquals(text, input.getDomProperty("value"));
        }

        assertEquals("Shadow DOM Level 3 (Deepest)",
                page.shadowRoot(3).findElement(By.cssSelector("[data-id='shadow-l3-label']")).getText());
    }
}
