package com.orangehrm.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage extends BasePage {

    private By searchNameField = By.cssSelector(".oxd-autocomplete-text-input input");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By noRecordsMessage = By.cssSelector(".oxd-text--span");
    private By tableRows = By.cssSelector(".oxd-table-body .oxd-table-row");

    public PIMPage(WebDriver driver) {
        super(driver);
    }

    public void searchEmployeeByName(String name) {
        type(searchNameField, name);
        click(searchButton);
    }

    public boolean hasResults() {
        waitForElementToDisappear(By.cssSelector(".oxd-loading-spinner"));
        return isElementVisible(tableRows);
    }

    public boolean isNoRecordsDisplayed() {
        return isElementVisible(noRecordsMessage);
    }

    public boolean isOnPIMPage() {
        waitForUrlContains("pim");
        return driver.getCurrentUrl().contains("pim");
    }
}
