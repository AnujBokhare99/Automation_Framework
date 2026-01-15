package com.flipkart.automation.driver;

import com.flipkart.automation.config.ConfigReader;
import com.flipkart.automation.exceptions.FrameworkException;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.time.Duration;

public final class DriverFactory {
    private DriverFactory() {}

    public static WebDriver createDriver() {
        BrowserType browser = BrowserType.valueOf(ConfigReader.getString("browser").toUpperCase());
        boolean headless = ConfigReader.getBoolean("headless");
        boolean remote = ConfigReader.getBoolean("remote");

        MutableCapabilities options = buildOptions(browser, headless);

        try {
            WebDriver driver;
            if (remote) {
                String gridUrl = ConfigReader.getString("gridUrl");
                driver = new RemoteWebDriver(new URL(gridUrl), options);
            } else {
                driver = createLocalDriver(browser, options);
            }

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicitWaitSeconds")));
            driver.manage().window().maximize();
            return driver;
        } catch (Exception e) {
            throw new FrameworkException("Failed to create WebDriver", e);
        }
    }

    private static WebDriver createLocalDriver(BrowserType browser, MutableCapabilities options) {
        switch (browser) {
            case CHROME:
                WebDriverManager.chromedriver().setup();
                return new org.openqa.selenium.chrome.ChromeDriver((ChromeOptions) options);
            case FIREFOX:
                WebDriverManager.firefoxdriver().setup();
                return new org.openqa.selenium.firefox.FirefoxDriver((FirefoxOptions) options);
            case EDGE:
                WebDriverManager.edgedriver().setup();
                return new org.openqa.selenium.edge.EdgeDriver((EdgeOptions) options);
            default:
                throw new FrameworkException("Unsupported browser: " + browser);
        }
    }

    private static MutableCapabilities buildOptions(BrowserType browser, boolean headless) {
        switch (browser) {
            case CHROME:
                ChromeOptions co = new ChromeOptions();
                co.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                if (headless) co.addArguments("--headless=new");
                co.addArguments("--disable-notifications");
                return co;
            case FIREFOX:
                FirefoxOptions fo = new FirefoxOptions();
                fo.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                if (headless) fo.addArguments("-headless");
                return fo;
            case EDGE:
                EdgeOptions eo = new EdgeOptions();
                eo.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                if (headless) eo.addArguments("--headless=new");
                eo.addArguments("--disable-notifications");
                return eo;
            default:
                throw new FrameworkException("Unsupported browser: " + browser);
        }
    }
}