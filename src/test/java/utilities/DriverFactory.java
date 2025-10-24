package utilities;

import java.io.File;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {

    private static WebDriver driver;

    // Get a Firefox WebDriver instance
    public static WebDriver getDriver() {
        if (driver == null) {
            // Set geckodriver to the actual location on your desktop
            System.setProperty("webdriver.gecko.driver", "/Users/Aayush/Desktop/Selenium/geckodriver");

            // Point to Firefox binary
            FirefoxBinary binary = new FirefoxBinary(new File("/Applications/Firefox.app/Contents/MacOS/firefox"));
            FirefoxOptions options = new FirefoxOptions();
            options.setBinary(binary);

            // Initialize driver
            driver = new FirefoxDriver(options);
        }
        return driver;
    }

    // Quit the driver
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
