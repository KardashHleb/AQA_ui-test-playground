package com.example.aqa.tests;

import com.example.aqa.pages.DynamicTablePage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DynamicTableTest extends BaseUiTest {

    @Test
    void chromeCpuInTableMatchesYellowLabel() {
        DynamicTablePage page = new DynamicTablePage(driver).open(BASE_URL);

        String cpu = page.getCellValue("Chrome", "CPU");

        assertEquals("Chrome CPU: " + cpu, page.getYellowLabelText());
    }
}
