package com.flipkart.automation.tests.wishlist;

import com.flipkart.automation.pages.HomePage;
import com.flipkart.automation.pages.WishlistPage;
import com.flipkart.automation.tests.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WishlistTests extends BaseTest {

    @Test
    public void wishlist_action_should_not_break_flow() {
        WishlistPage wishlist = new HomePage()
                .search("iphone")
                .openFirstProduct()
                .addToWishlistIfPresent();

        Assert.assertNotNull(wishlist, "Wishlist page object should be created");
    }
}