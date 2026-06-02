package com.example.aqa.tests;

import com.example.aqa.pages.FramesPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

class FramesTest extends BaseUiTest {

    @Test
    void clickButtonsInOuterAndInnerFrames() {
        FramesPage page = new FramesPage(driver).open(BASE_URL);

        page.clickButtonsInOuterFrame();
        page.clickButtonsInInnerFrame();
    }
}
