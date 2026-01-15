package com.flipkart.automation.pages;

import com.flipkart.automation.driver.DriverManager;
import com.flipkart.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {
    protected WebDriver driver;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
    }

    protected void waitForPageReady() {
        WaitUtils.documentReady(driver);
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}