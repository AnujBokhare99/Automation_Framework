package com.flipkart.automation.pages;

import org.openqa.selenium.By;

public class WishlistPage extends BasePage {

    private final By wishlistTitle = By.xpath("//*[contains(text(),'My Wishlist') or contains(text(),'Wishlist')]");

    public boolean isWishlistVisible() {
        return isDisplayed(wishlistTitle);
    }
}