package com.example.aqa.tests;

import com.example.aqa.pages.DynamicIdPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

class DynamicIdTest extends BaseUiTest {

    @Test
    void clickButtonWithoutUsingDynamicId() {
        new DynamicIdPage(driver)
                .open(BASE_URL)
                .clickDynamicIdButton();
    }
}
