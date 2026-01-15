package com.flipkart.automation.tests.pdp;

import com.flipkart.automation.pages.HomePage;
import com.flipkart.automation.pages.ProductDetailsPage;
import com.flipkart.automation.tests.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductDetailsTests extends BaseTest {

    @Test
    public void pdp_should_show_title() {
        ProductDetailsPage pdp = new HomePage()
                .search("iphone")
                .openFirstProduct();

        String title = pdp.getTitle();
        Assert.assertTrue(title != null && title.trim().length() > 0, "PDP title must be present");
    }
}