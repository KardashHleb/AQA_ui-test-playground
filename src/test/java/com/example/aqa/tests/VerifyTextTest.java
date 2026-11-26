package com.example.aqa.tests;

import com.example.aqa.pages.VerifyTextPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VerifyTextTest extends BaseUiTest {

    @Test
    void elementIsFoundByNormalizedText() {
        VerifyTextPage page = new VerifyTextPage(driver).open(BASE_URL);

        assertEquals("Welcome UserName!", page.getWelcomeText());
    }
}
