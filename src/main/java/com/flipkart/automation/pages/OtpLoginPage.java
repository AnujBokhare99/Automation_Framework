package com.flipkart.automation.pages;

import com.flipkart.automation.utils.ElementActions;
import com.flipkart.automation.utils.WaitUtils;
import org.openqa.selenium.By;

import java.time.Duration;

public class OtpLoginPage extends BasePage {

    private final By loginLink = By.xpath("//a[contains(text(),'Login') or contains(text(),'Sign Up')]");
    private final By phoneOrEmailInput = By.xpath("//span[normalize-space()='Enter Email/Mobile number']/ancestor::label/preceding-sibling::input | //span[normalize-space()='Enter Email/Mobile number']/ancestor::label/ancestor::div[1]//input");
    private final By requestOtpBtn = By.xpath("//button[.//span[contains(normalize-space(),'Request OTP')] or contains(normalize-space(.),'Request OTP')]");
    private final By otpInput = By.cssSelector("input[autocomplete='one-time-code'], input[maxlength='6'], input[maxlength='1']");
    private final By verifyBtn = By.xpath("//button[normalize-space(.)='Verify' or .//span[normalize-space(.)='Verify']]");
    private final By otpPrompt = By.xpath("//*[contains(normalize-space(.),'Please enter the OTP')]");
    private final By inlineError = By.xpath("//*[self::div or self::span][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'please enter valid') or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'invalid') or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'please enter')]");

    public OtpLoginPage openLogin() {
        if (isDisplayed(loginLink)) {
            ElementActions.safeClick(driver, loginLink);
        }
        return this;
    }

    public OtpLoginPage requestOtp(String phoneOrEmail) {
        ElementActions.safeClick(driver, phoneOrEmailInput);
        ElementActions.safeType(driver, phoneOrEmailInput, phoneOrEmail);
        ElementActions.safeClick(driver, requestOtpBtn);
        return this;
    }

    public boolean isOtpInputVisible() {
        try {
            WaitUtils.visible(driver, otpInput, Duration.ofSeconds(8));
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }

    public boolean isOtpScreenVisible() {
        try {
            WaitUtils.visible(driver, verifyBtn, Duration.ofSeconds(8));
            return true;
        } catch (RuntimeException ignored) {
            // fallback marker
        }

        try {
            WaitUtils.visible(driver, otpPrompt, Duration.ofSeconds(4));
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }

    public boolean isInlineErrorVisible() {
        try {
            return driver.findElement(inlineError).isDisplayed();
        } catch (RuntimeException e) {
            return false;
        }
    }

    public String getInlineErrorText() {
        try {
            return driver.findElement(inlineError).getText().trim();
        } catch (RuntimeException e) {
            return "";
        }
    }

    public HomePage submitOtpManually(String otp) {
        // locator can vary; we keep it flexible + explicit wait
        if (isOtpInputVisible()) {
            ElementActions.safeType(driver, otpInput, otp);
            ElementActions.safeClick(driver, verifyBtn);
            return new HomePage();
        } else {
            throw new RuntimeException("OTP input is not visible");
        }
    }
}