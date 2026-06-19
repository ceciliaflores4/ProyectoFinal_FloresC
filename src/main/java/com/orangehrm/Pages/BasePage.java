package com.orangehrm.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
        protected WebDriver driver;
        protected WebDriverWait wait;

        public BasePage(WebDriver driver) {
            this.driver = driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        }

        public void click(By locator) {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        }

        public void type(By locator, String text) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
        }

        public String getText(By locator) {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
        }

        public boolean isElementVisible(By locator) {
            try {
                return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
            } catch (Exception e) {
                return false;
            }
        }

        public void waitForUrlContains(String text) {
            wait.until(ExpectedConditions.urlContains(text));
        }

        public void waitForElementToDisappear(By locator) {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        }
    }

