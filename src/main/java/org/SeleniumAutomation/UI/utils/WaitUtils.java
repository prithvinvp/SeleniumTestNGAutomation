package org.SeleniumAutomation.UI.utils;

import org.SeleniumAutomation.UI.configs.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

public class WaitUtils {

    /**
     * method to create fluent wait
     * @param driver - webDriver details
     * @return - return the fluent wait
     */
    public static FluentWait<WebDriver> fluentWait(WebDriver driver) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("app.maxTimeOut"))))
                .pollingEvery(Duration.ofMillis(Integer.parseInt(ConfigReader.getProperty("app.pollingFrequency"))))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(TimeoutException.class);
    }

    /**
     * method to wait for the element to be clickable
     * @param driver - details of the web driver
     * @param element - details of the web element
     * @return - returns a web element
     */
    public static WebElement waitForElementToBeClickable(WebDriver driver, WebElement element) {
        try {
            return fluentWait(driver).until(ExpectedConditions.visibilityOf(element));
        } catch (TimeoutException | NoSuchElementException e) {
            LogUtils.error(WaitUtils.class, "Timed out waiting for element to be visible: " + element,e);
            return null;
        }
    }

    /**
     * method to wait for element to be visible
     * @param driver - details of the web driver
     * @param element - details of the web element
     * @return - returns a web element
     */
    public static WebElement waitForElementToBeVisible(WebDriver driver, WebElement element) {
        try {
            return fluentWait(driver).until(ExpectedConditions.elementToBeClickable(element));
        } catch (TimeoutException | NoSuchElementException e) {
            LogUtils.error(WaitUtils.class,"Timed out waiting for element to be clickable: " + element,e);
            return null;
        }
    }

    /**
     * method to wait for element to be disappeared
     * @param driver - details of the web driver
     * @param element - details of the web element
     * @return - returns the true or false
     */
    public static boolean waitForElementToDisappear(WebDriver driver, WebElement element) {
        try {
            return fluentWait(driver).until(ExpectedConditions.invisibilityOf(element));
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * method to wait for text to be present
     * @param driver - details of the web driver
     * @param element - details of the web element
     * @param text - text that needs to be evaluated
     * @return - returns the true or false
     */
    public static boolean waitForTextToBePresentInElement(WebDriver driver, WebElement element, String text) {
        try {
            return fluentWait(driver).until(ExpectedConditions.textToBePresentInElement(element, text));
        } catch (TimeoutException | NoSuchElementException e) {
            LogUtils.error(WaitUtils.class,"Timed out waiting for text '" + text + "' to be present in element: " + element,e);
            return false;
        }
    }

    /**
     * method to wait for element to be selected
     * @param driver - details of the web driver
     * @param element - details of the web element
     * @return - return the true or false
     */
    public static boolean waitForElementToBeSelected(WebDriver driver, WebElement element) {
        try {
            return fluentWait(driver).until(ExpectedConditions.elementToBeSelected(element));
        } catch (TimeoutException | NoSuchElementException e) {
            LogUtils.error(WaitUtils.class,"Timed out waiting for element to be selected: " + element, e);
            return false;
        }
    }

    /**
     * method to wait for number of windows to be present
     * @param driver - details of the web driver
     * @param number - number of windows
     * @return - returns the true or false
     */
    public static boolean waitForNumberOfWindowsToBe(WebDriver driver, int number) {
        try {
            return fluentWait(driver).until(ExpectedConditions.numberOfWindowsToBe(number));
        } catch (TimeoutException e) {
            LogUtils.error(WaitUtils.class,"Timed out waiting for number of windows to be " + number, e);
            return false;
        }
    }

    /**
     * method to wait for alert
     * @param driver - details of the web driver
     * @return - return the alert
     */
    public static Alert waitForAlert(WebDriver driver) {
        try {
            return fluentWait(driver)
                    .ignoring(NoAlertPresentException.class)
                    .until(ExpectedConditions.alertIsPresent());
        } catch (TimeoutException e) {
            LogUtils.error(WaitUtils.class,"Timed out waiting for an alert to be present.", e);
            return null;
        }
    }
}
