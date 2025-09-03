package org.SeleniumAutomation.UI.driver;

import org.openqa.selenium.WebDriver;

public class DriverManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    /**
     * method to get the driver instance
     * @return - returns the WebDriver Instance
     */
    public static WebDriver getDriver() {
        return driver.get();
    }

    /**
     * method to set the driver
     * @param webDriver - variable name
     */
    public static void setDriver(WebDriver webDriver) {
        driver.set(webDriver);
    }

    /**
     * method to quit the driver instance after finishing
     */
    public static void unload() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
