package com.example.aqa.tests;

import com.example.aqa.pages.AlertsPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AlertsTest extends BaseUiTest {

    @Test
    void alertIsAccepted() {
        AlertsPage page = new AlertsPage(driver).open(BASE_URL);

        page.clickAlert();

        assertEquals("Today is a working day.\nOr less likely a holiday.", page.acceptDialog());
    }

    @Test
    void confirmIsAccepted() {
        AlertsPage page = new AlertsPage(driver).open(BASE_URL);

        page.clickConfirm();
        assertEquals("Today is Friday.\nDo you agree?", page.acceptDialog());

        // The page answers with a follow-up alert after about a second
        assertEquals("Yes", page.acceptDialog());
    }

    @Test
    void promptIsAnsweredWithNonDefaultValue() {
        AlertsPage page = new AlertsPage(driver).open(BASE_URL);

        page.clickPrompt();
        page.answerPrompt("dogs");

        assertEquals("User value: dogs", page.acceptDialog());
    }
}
