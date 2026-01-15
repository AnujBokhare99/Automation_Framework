package com.flipkart.automation.pages;

import com.flipkart.automation.utils.ElementActions;
import com.flipkart.automation.utils.WaitUtils;
import org.openqa.selenium.By;

public class ProductDetailsPage extends BasePage {

    private final By productTitle = By.cssSelector("span.VU-ZEz");
    private final By addToCartBtn = By.xpath("//button[contains(.,'Add to cart')]");
    private final By goToCartBtn = By.xpath("//button[contains(.,'GO TO CART') or contains(.,'Go to cart')]");
    private final By wishlistBtn = By.xpath("//span[contains(text(),'Wishlist')]/ancestor::button | //button[contains(@aria-label,'wishlist')]");

    public String getTitle() {
        return ElementActions.safeGetText(driver, productTitle);
    }

    public CartPage addToCart() {
        ElementActions.safeClick(driver, addToCartBtn);
        if (isDisplayed(goToCartBtn)) {
            ElementActions.safeClick(driver, goToCartBtn);
        } else {
            WaitUtils.urlContains(driver, "/viewcart");
        }
        return new CartPage();
    }

    public WishlistPage addToWishlistIfPresent() {
        if (isDisplayed(wishlistBtn)) {
            ElementActions.safeClick(driver, wishlistBtn);
        }
        return new WishlistPage();
    }
}