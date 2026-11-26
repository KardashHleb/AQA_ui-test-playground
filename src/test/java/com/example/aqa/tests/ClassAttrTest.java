package com.example.aqa.tests;

import com.example.aqa.pages.ClassAttrPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClassAttrTest extends BaseUiTest {

    @Test
    void primaryButtonIsFoundByOneOfItsClasses() {
        ClassAttrPage page = new ClassAttrPage(driver).open(BASE_URL);

        page.clickPrimaryButton();

        assertEquals("Primary button pressed", page.acceptAlert());
    }
}
