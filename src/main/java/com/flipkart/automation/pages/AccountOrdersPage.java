package com.flipkart.automation.pages;

import com.flipkart.automation.utils.ElementActions;
import org.openqa.selenium.By;

public class AccountOrdersPage extends BasePage {

    private final By myAccountLink = By.xpath("//div[contains(text(),'My Account')]");
    private final By ordersLink = By.xpath("//div[contains(text(),'Orders')]");
    private final By ordersTitle = By.xpath("//*[contains(text(),'My Orders') or contains(text(),'Orders')]");

    public AccountOrdersPage openMyAccountIfPresent() {
        if (isDisplayed(myAccountLink)) ElementActions.safeClick(driver, myAccountLink);
        return this;
    }

    public AccountOrdersPage openOrdersIfPresent() {
        if (isDisplayed(ordersLink)) ElementActions.safeClick(driver, ordersLink);
        return this;
    }

    public boolean isOrdersPageVisible() {
        return isDisplayed(ordersTitle);
    }
}