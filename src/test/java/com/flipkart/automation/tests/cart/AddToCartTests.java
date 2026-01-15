package com.flipkart.automation.tests.cart;

import com.flipkart.automation.pages.CartPage;
import com.flipkart.automation.pages.HomePage;
import com.flipkart.automation.tests.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTests extends BaseTest {

    @Test
    public void add_to_cart_happy_path() {
        CartPage cart = new HomePage()
                .search("headphones")
                .openFirstProduct()
                .addToCart();

        Assert.assertTrue(cart.isCartPageLoaded(), "Cart page must load after add to cart");
        Assert.assertFalse(cart.isEmptyCart(), "Cart should not be empty after adding an item (if add succeeded)");
    }
}