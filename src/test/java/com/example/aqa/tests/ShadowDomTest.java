package com.example.aqa.tests;

import com.example.aqa.pages.ShadowDomPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ShadowDomTest extends BaseUiTest {

    private static final String GUID_PATTERN = "[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}";

    @Test
    void guidIsGeneratedInsideShadowDom() {
        ShadowDomPage page = new ShadowDomPage(driver).open(BASE_URL);

        page.clickGenerate();

        String guid = page.getGuid();
        assertTrue(guid.matches(GUID_PATTERN), "Not a GUID: " + guid);
    }
}
