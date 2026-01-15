package com.flipkart.automation.tests.base;

import com.flipkart.automation.config.ConfigReader;
import com.flipkart.automation.driver.DriverFactory;
import com.flipkart.automation.driver.DriverManager;
import com.flipkart.automation.pages.HomePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

@Listeners({com.flipkart.automation.tests.listeners.TestListener.class})
public abstract class BaseTest {

    private static final Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        WebDriver driver = DriverFactory.createDriver();
        DriverManager.setDriver(driver);

        driver.get(ConfigReader.getString("baseUrl"));

        boolean closeInitialLoginModal = true;
        try {
            closeInitialLoginModal = ConfigReader.getBoolean("closeInitialLoginModal");
        } catch (RuntimeException ignored) {
            // default true
        }

        String strategy = com.flipkart.automation.config.ConfigReader.getString("authStrategy");
        if ("COOKIE_SESSION".equalsIgnoreCase(strategy)) {
            String sessionFile = com.flipkart.automation.config.ConfigReader.getString("sessionFile");
            try {
                com.flipkart.automation.utils.SessionUtils.loadCookies(driver, sessionFile);
                driver.navigate().refresh();
                new com.flipkart.automation.pages.HomePage().closeLoginModalIfPresent();
            } catch (RuntimeException e) {
                log.warn("Cookie session not loaded. Continuing without authentication. Reason: {}", e.getMessage());
            }
        }

        if (closeInitialLoginModal) {
            new HomePage().closeLoginModalIfPresent();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver driver = DriverManager.getDriver();
        try {
            boolean keepBrowserOpen = false;
            try {
                keepBrowserOpen = ConfigReader.getBoolean("keepBrowserOpen");
            } catch (RuntimeException ignored) {
                // default false
            }

            if (driver != null && !keepBrowserOpen) driver.quit();
        } finally {
            DriverManager.unload();
        }
    }
}