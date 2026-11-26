package com.example.aqa.tests;

import com.example.aqa.pages.GeolocationPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GeolocationTest extends BaseUiTest {

    /**
     * The playground is served over plain http, and browsers allow geolocation only on secure
     * origins (https or localhost). So the request is always rejected and the "unavailable" branch
     * is what can be checked here.
     */
    @Test
    void locationIsUnavailableWhenAccessIsDenied() {
        GeolocationPage page = new GeolocationPage(driver).open(BASE_URL);

        page.requestLocation();

        assertEquals("unavailable", page.waitForResult());
    }
}
