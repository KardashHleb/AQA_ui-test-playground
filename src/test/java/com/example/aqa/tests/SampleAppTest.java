package com.example.aqa.tests;

import com.example.aqa.pages.SampleAppPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SampleAppTest extends BaseUiTest {

    private static final String VALID_PASSWORD = "pwd";

    @Test
    void successfulLoginWithNonEmptyUserName() {
        String userName = "testuser";

        SampleAppPage page = new SampleAppPage(driver).open(BASE_URL);
        page.login(userName, VALID_PASSWORD);

        assertEquals("Welcome, " + userName + "!", page.getLoginStatusText());
    }
}
