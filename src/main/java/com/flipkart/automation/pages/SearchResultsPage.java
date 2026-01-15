package com.flipkart.automation.pages;

import com.flipkart.automation.utils.ElementActions;
import com.flipkart.automation.utils.WaitUtils;
import org.openqa.selenium.By;

public class SearchResultsPage extends BasePage {

    private final By resultsTitle = By.cssSelector("span.BUOuZu");
    private final By firstProductLink = By.cssSelector("a.CGtC98"); // may vary
    private final By sortDropdown = By.xpath("//div[contains(text(),'Sort By')]/following::div[1]");
    private final By sortLowToHigh = By.xpath("//div[contains(text(),'Price -- Low to High')]");
    private final By filterAssured = By.xpath("//div[contains(text(),'Flipkart Assured')]/preceding-sibling::div");

    public String getResultsTitle() {
        return ElementActions.safeGetText(driver, resultsTitle);
    }

    public SearchResultsPage applyFlipkartAssuredFilterIfPresent() {
        if (isDisplayed(filterAssured)) {
            ElementActions.safeClick(driver, filterAssured);
        }
        return this;
    }

    public SearchResultsPage sortByLowToHigh() {
        if (isDisplayed(sortLowToHigh)) {
            ElementActions.safeClick(driver, sortLowToHigh);
        } else if (isDisplayed(sortDropdown)) {
            ElementActions.safeClick(driver, sortDropdown);
            ElementActions.safeClick(driver, sortLowToHigh);
        }
        return this;
    }

    public ProductDetailsPage openFirstProduct() {
        WaitUtils.visible(driver, firstProductLink);
        String current = driver.getWindowHandle();
        ElementActions.safeClick(driver, firstProductLink);

        // Flipkart often opens product in new tab
        for (String w : driver.getWindowHandles()) {
            if (!w.equals(current)) {
                driver.switchTo().window(w);
                break;
            }
        }
        return new ProductDetailsPage();
    }
}