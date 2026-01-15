package com.flipkart.automation.tests.auth;

import com.flipkart.automation.pages.OtpLoginPage;
import com.flipkart.automation.tests.base.BaseTest;
import com.flipkart.automation.utils.TestDataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class LoginTests extends BaseTest {

    @Test(dataProvider = "users", dataProviderClass = TestDataProviders.class)
    public void login_scenarios(Map<String, Object> user) {
        String type = String.valueOf(user.get("type"));
        String username = String.valueOf(user.get("username"));

        OtpLoginPage otp = new OtpLoginPage().openLogin().requestOtp(username);

        boolean otpScreenReached;
        try {
            otpScreenReached = otp.isOtpScreenVisible();
        } catch (RuntimeException e) {
            otpScreenReached = false;
        }

        if ("valid".equalsIgnoreCase(type)) {
            Assert.assertTrue(otpScreenReached, "Expected OTP input to be visible for valid user");
        } else if ("invalid_format".equalsIgnoreCase(type)) {
            Assert.assertTrue(otp.isInlineErrorVisible(), "Expected validation error for invalid phone/email format");
            Assert.assertFalse(otpScreenReached, "OTP input should not be visible for invalid format");
        } else if ("unknown_number".equalsIgnoreCase(type)) {
            // Flipkart behavior varies; some numbers reach OTP screen, others are rejected by validation.
            boolean errorVisible = otp.isInlineErrorVisible();
            Assert.assertTrue(otpScreenReached || errorVisible,
                    "Expected either OTP screen or validation error for unknown number. Error: " + otp.getInlineErrorText());
        } else {
            Assert.fail("Unsupported test data type: " + type);
        }
    }
}