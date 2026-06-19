package com.orangehrm.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private By dashboardHeader = By.cssSelector(".oxd-topbar-header-breadcrumb h6");
    private By pimMenuItem = By.cssSelector("a[href*='viewEmployeeList']");
    private By userDropdown = By.cssSelector(".oxd-userdropdown-tab");
    private By logoutOption = By.cssSelector("a[href*='logout']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void goToPIM() {
        waitForUrlContains("dashboard");
        click(pimMenuItem);
    }

    public void logout() {
        click(userDropdown);
        click(logoutOption);
    }

    public boolean isOnDashboard() {
        waitForUrlContains("dashboard");
        return driver.getCurrentUrl().contains("dashboard");
    }

    public String getHeaderText() {
        return getText(dashboardHeader);
    }
}
