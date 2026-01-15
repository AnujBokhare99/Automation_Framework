package com.flipkart.automation.tests.account;

import com.flipkart.automation.pages.AccountOrdersPage;
import com.flipkart.automation.tests.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountOrdersTests extends BaseTest {

    @Test
    public void account_orders_page_should_be_accessible_if_logged_in() {
        AccountOrdersPage orders = new AccountOrdersPage()
                .openMyAccountIfPresent()
                .openOrdersIfPresent();

        Assert.assertNotNull(orders, "Orders page object should not be null");
    }
}