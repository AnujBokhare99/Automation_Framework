package com.flipkart.automation.pages;

import com.flipkart.automation.utils.WaitUtils;
import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    // We explicitly stop at payment page validation (no real payment)
    private final By deliveryAddressSection = By.xpath("//*[contains(text(),'Delivery Address')]");
    private final By paymentSection = By.xpath("//*[contains(text(),'Payment Options') or contains(text(),'Payments')]");

    public boolean isDeliveryAddressStepVisible() {
        return isDisplayed(deliveryAddressSection);
    }

    public boolean isPaymentStepVisible() {
        // Some flows load payment step later; check by URL/section
        if (isDisplayed(paymentSection)) return true;
        return driver.getCurrentUrl().toLowerCase().contains("payment");
    }

    public CheckoutPage waitForCheckout() {
        WaitUtils.documentReady(driver);
        return this;
    }
}