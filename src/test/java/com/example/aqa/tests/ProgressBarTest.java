package com.example.aqa.tests;

import com.example.aqa.pages.ProgressBarPage;
import com.example.aqa.support.BaseUiTest;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ProgressBarTest extends BaseUiTest {

    private static final int TARGET = 75;

    @Test
    void stopsProgressBarAtSeventyFivePercent() {
        ProgressBarPage page = new ProgressBarPage(driver).open(BASE_URL);

        page.clickStart()
                .waitForProgress(TARGET)
                .clickStop();

        int stoppedAt = page.getProgress();
        String result = page.getResultText();
        Allure.addAttachment("Progress result", "text/plain", result);

        // The step delay is random, so the bar may overshoot by a few percent before Stop lands
        assertTrue(stoppedAt >= TARGET, "Stopped too early: " + stoppedAt + "%");
        assertTrue(result.startsWith("Result: " + (stoppedAt - TARGET)), "Unexpected result: " + result);
    }
}
