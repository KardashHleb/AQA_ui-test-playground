package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DynamicTablePage {

    private static final String PATH = "/dynamictable";

    private static final By COLUMN_HEADERS = By.cssSelector("[role='columnheader']");
    private static final By ROWS = By.cssSelector("[role='rowgroup'] [role='row']");
    private static final By CELLS = By.cssSelector("[role='cell']");
    private static final By YELLOW_LABEL = By.cssSelector("p.bg-warning");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public DynamicTablePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Dynamic Table page")
    public DynamicTablePage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    /** Columns and rows are shuffled on every load, so both are looked up by their text. */
    @Step("Get '{column}' value for '{rowName}' row")
    public String getCellValue(String rowName, String column) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(YELLOW_LABEL));

        List<WebElement> headers = driver.findElements(COLUMN_HEADERS);
        int columnIndex = -1;
        for (int i = 0; i < headers.size(); i++) {
            if (headers.get(i).getText().trim().equals(column)) {
                columnIndex = i;
                break;
            }
        }
        if (columnIndex < 0) {
            throw new IllegalStateException("Column not found: " + column);
        }

        for (WebElement row : driver.findElements(ROWS)) {
            List<WebElement> cells = row.findElements(CELLS);
            if (!cells.isEmpty() && cells.get(0).getText().trim().equals(rowName)) {
                return cells.get(columnIndex).getText().trim();
            }
        }
        throw new IllegalStateException("Row not found: " + rowName);
    }

    public String getYellowLabelText() {
        return driver.findElement(YELLOW_LABEL).getText().trim();
    }
}
