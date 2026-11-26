package com.example.aqa.tests;

import com.example.aqa.pages.ClearInputPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClearInputTest extends BaseUiTest {

    @Test
    void allPrefilledFieldsAreCleared() {
        ClearInputPage page = new ClearInputPage(driver).open(BASE_URL);

        List<WebElement> fields = page.getFields();
        assertEquals(9, fields.size(), "Unexpected number of fields");

        for (WebElement field : fields) {
            page.clear(field);
            assertEquals("", page.getValue(field), "Field not cleared: " + field.getDomAttribute("id"));
        }

        assertEquals("All fields are cleared!", page.getStatus());
    }
}
