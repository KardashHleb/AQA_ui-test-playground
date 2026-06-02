package com.example.aqa.tests;

import com.example.aqa.pages.TextInputPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TextInputTest extends BaseUiTest {

    @Test
    void buttonNameChangesAfterTextInput() {
        String newButtonName = "MyButton";

        TextInputPage page = new TextInputPage(driver).open(BASE_URL);
        page.setNewButtonName(newButtonName);
        page.clickUpdatingButton();

        assertEquals(newButtonName, page.getUpdatingButtonText());
    }
}
