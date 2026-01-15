package com.flipkart.automation.tests.plp;

import com.flipkart.automation.pages.HomePage;
import com.flipkart.automation.pages.SearchResultsPage;
import com.flipkart.automation.tests.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductListingTests extends BaseTest {

    @Test
    public void plp_apply_filter_and_sort() {
        SearchResultsPage plp = new HomePage()
                .search("laptop")
                .applyFlipkartAssuredFilterIfPresent()
                .sortByLowToHigh();

        Assert.assertNotNull(plp.getResultsTitle(), "PLP results title should be available");
    }
}