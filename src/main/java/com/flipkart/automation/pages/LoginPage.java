package com.flipkart.automation.pages;

import com.flipkart.automation.utils.ElementActions;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By loginLink = By.xpath("//a[contains(text(),'Login') or contains(text(),'Sign Up')]");
    private final By usernameInput = By.cssSelector("input.c3Bd2c.yXUQVt");
    private final By passwordInput = By.cssSelector("input[type='password']");
    private final By loginBtn = By.xpath("//button/span[contains(text(),'Login')]/ancestor::button");
    private final By errorMsg = By.cssSelector("span._2YULOR");

    public LoginPage openLogin() {
        if (isDisplayed(loginLink)) {
            ElementActions.safeClick(driver, loginLink);
        }
        return this;
    }

    public HomePage login(String username, String password) {
        ElementActions.safeType(driver, usernameInput, username);
        ElementActions.safeType(driver, passwordInput, password);
        ElementActions.safeClick(driver, loginBtn);
        return new HomePage();
    }

    public String getErrorMessageIfAny() {
        if (!isDisplayed(errorMsg)) return "";
        return driver.findElement(errorMsg).getText().trim();
    }
}