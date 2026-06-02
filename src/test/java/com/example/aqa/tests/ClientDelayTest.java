package com.example.aqa.tests;

import com.example.aqa.pages.ClientDelayPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static com.example.aqa.pages.ClientDelayPage.CLIENT_SIDE_LABEL_TEXT;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ClientDelayTest extends BaseUiTest {

    @Test
    void waitsForClientSideLabelAndClicksIt() {
        ClientDelayPage page = new ClientDelayPage(driver).open(BASE_URL);

        page.clickTriggerButton();

        assertEquals(CLIENT_SIDE_LABEL_TEXT, page.getClientSideLabelText());
        page.clickClientSideLabel();
    }
}
