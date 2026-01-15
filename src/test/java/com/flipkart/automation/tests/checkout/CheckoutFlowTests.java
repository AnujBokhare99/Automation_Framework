package com.flipkart.automation.tests.checkout;

import com.flipkart.automation.pages.CheckoutPage;
import com.flipkart.automation.tests.base.BaseTest;
import com.flipkart.automation.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutFlowTests extends BaseTest {

    @Test
    public void checkout_should_reach_payment_step_without_payment() {
        CheckoutPage checkout = new HomePage()
                .search("headphones")
                .openFirstProduct()
                .addToCart()
                .clickPlaceOrder()
                .waitForCheckout();


        boolean deliveryVisible = checkout.isDeliveryAddressStepVisible();
        boolean paymentVisible = checkout.isPaymentStepVisible();

        Assert.assertTrue(deliveryVisible || paymentVisible,
                "Expected checkout to show delivery address or payment step (stop before real payment).");
    }
}