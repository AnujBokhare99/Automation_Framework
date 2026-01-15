package com.flipkart.automation.pages;

import com.flipkart.automation.utils.ElementActions;
import com.flipkart.automation.utils.WaitUtils;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    // Flipkart frequently shows a login modal on first load
    private final By loginModalCloseBtn = By.cssSelector("button._2KpZ6l._2doB4z");
    private final By searchBox = By.name("q");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By accountMenu = By.cssSelector("div._1psGvi");
    private final By logoutLink = By.xpath("//div[contains(text(),'Logout')]");

    public HomePage closeLoginModalIfPresent() {
        waitForPageReady();
        if (isDisplayed(loginModalCloseBtn)) {
            ElementActions.safeClick(driver, loginModalCloseBtn);
            WaitUtils.invisible(driver, loginModalCloseBtn);
        }
        return this;
    }

    public SearchResultsPage search(String query) {
        closeLoginModalIfPresent();
        ElementActions.safeType(driver, searchBox, query);
        ElementActions.safeClick(driver, searchButton);
        return new SearchResultsPage();
    }

    public HomePage openAccountMenu() {
        ElementActions.safeClick(driver, accountMenu);
        return this;
    }

    public HomePage logoutIfVisible() {
        openAccountMenu();
        if (isDisplayed(logoutLink)) {
            ElementActions.safeClick(driver, logoutLink);
        }
        return this;
    }
}