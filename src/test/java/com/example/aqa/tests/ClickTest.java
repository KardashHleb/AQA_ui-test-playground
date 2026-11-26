package com.example.aqa.tests;

import com.example.aqa.pages.ClickPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ClickTest extends BaseUiTest {

    @Test
    void buttonTurnsGreenAfterPhysicalClick() {
        ClickPage page = new ClickPage(driver).open(BASE_URL);

        page.clickBadButton();

        assertTrue(page.isButtonGreen());
    }
}
