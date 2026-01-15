package com.flipkart.automation.utils;

import org.openqa.selenium.*;

public final class ElementActions {
    private ElementActions() {}

    public static void safeClick(WebDriver driver, By locator) {
        try {
            WaitUtils.clickable(driver, locator).click();
        } catch (RuntimeException e) {
            WebElement el = WaitUtils.visible(driver, locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    public static void safeType(WebDriver driver, By locator, String text) {
        WebElement el = WaitUtils.visible(driver, locator);
        try {
            el.click();
        } catch (RuntimeException ignored) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].focus();", el);
        }
        el.clear();
        el.sendKeys(text);
    }

    public static String safeGetText(WebDriver driver, By locator) {
        return WaitUtils.visible(driver, locator).getText();
    }
}