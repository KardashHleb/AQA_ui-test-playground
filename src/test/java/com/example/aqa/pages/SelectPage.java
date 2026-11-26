package com.example.aqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.regex.Pattern;

public class SelectPage {

    private static final String PATH = "/select";

    public static final String LANGUAGE = "selectLanguage";
    public static final String CITY = "selectCity";
    public static final String PRODUCT = "selectProduct";
    public static final String COLORS = "selectColors";
    public static final String FRUITS = "selectFruits";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SelectPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Select page")
    public SelectPage open(String baseUrl) {
        driver.get(baseUrl + PATH);
        return this;
    }

    public Select select(String id) {
        return new Select(wait.until(ExpectedConditions.elementToBeClickable(By.id(id))));
    }

    /**
     * Selects every option whose text matches the regex. Non-breaking spaces are turned into
     * ordinary ones before matching, so the pattern can be written with normal spaces.
     */
    @Step("Select options of '{id}' matching /{regex}/")
    public int selectByRegex(String id, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Select select = select(id);
        int matched = 0;
        for (WebElement option : select.getOptions()) {
            String text = option.getText().replace(' ', ' ');
            if (pattern.matcher(text).matches()) {
                select.selectByValue(option.getDomAttribute("value"));
                matched++;
                if (!select.isMultiple()) {
                    break;
                }
            }
        }
        return matched;
    }

    /** Status label under the control, with non-breaking spaces normalized. */
    public String getStatus(String id) {
        String statusId = "status" + id.substring("select".length());
        return driver.findElement(By.id(statusId)).getText().replace(' ', ' ');
    }
}
