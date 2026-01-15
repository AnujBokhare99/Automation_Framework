package com.flipkart.automation.pages;

import com.flipkart.automation.utils.ElementActions;
import org.openqa.selenium.By;

public class CartPage extends BasePage {

    private final By cartTitle = By.xpath("//span[contains(text(),'Cart')]");
    private final By placeOrderBtn = By.xpath("//span[contains(text(),'Place Order')]/ancestor::button");
    private final By emptyCartText = By.xpath("//*[contains(text(),'Missing Cart items') or contains(text(),'Your cart is empty')]");

    public boolean isCartPageLoaded() {
        return isDisplayed(cartTitle) || driver.getCurrentUrl().contains("viewcart");
    }

    public boolean isEmptyCart() {
        return isDisplayed(emptyCartText);
    }

    public CheckoutPage clickPlaceOrder() {
        ElementActions.safeClick(driver, placeOrderBtn);
        return new CheckoutPage();
    }
}