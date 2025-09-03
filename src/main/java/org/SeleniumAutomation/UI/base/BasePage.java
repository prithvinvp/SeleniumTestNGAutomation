package org.SeleniumAutomation.UI.base;

import org.SeleniumAutomation.UI.exceptions.FrameworkException;
import org.SeleniumAutomation.UI.utils.LogUtils;
import org.SeleniumAutomation.UI.utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /**
     * method to click on the web element
     * @param element - web element details
     * @param elementName - web element name
     */
    protected void click(WebElement element, String elementName){
        try{
            WebElement clickableElement = WaitUtils.waitForElementToBeClickable(driver, element);
            if (clickableElement != null) {
                clickableElement.click();
                LogUtils.info(BasePage.class,"Clicked on " + elementName);
            }
        }catch(TimeoutException | NoSuchElementException | StaleElementReferenceException | ElementClickInterceptedException | FrameworkException e){
            LogUtils.error(BasePage.class,"Failed to click on " + elementName + " as element was not clickable.", e);
        }
    }

    /**
     * method to get the text
     * @param element - web element details
     * @param elementName - web element name
     * @return - returns a string
     */
    protected String getText(WebElement element, String elementName){
        try{
            WebElement visibleElement = WaitUtils.waitForElementToBeVisible(driver, element);
            if (visibleElement != null) {
                String text = visibleElement.getText();
                LogUtils.info(BasePage.class,"Got text from " + elementName + ": " + text);
                return text;
            }
        }catch( StaleElementReferenceException | NoSuchElementException | TimeoutException | FrameworkException e){
            LogUtils.error( BasePage.class,"Failed to get text from " + elementName + " as element was not visible", e);
        }

        return null;
    }

    /**
     * method to send the text
     * @param element - Web Element details
     * @param text - text message to enter
     * @param elementName - name of the web element
     */
    protected void type(WebElement element, String text, String elementName){
        try{
            WebElement visibleElement = WaitUtils.waitForElementToBeVisible(driver, element);
            if (visibleElement != null) {
                visibleElement.clear();
                visibleElement.sendKeys(text);
                LogUtils.info( BasePage.class,"Entered text into " + elementName + ": " + text);
            }
        }catch(TimeoutException | NoSuchElementException | StaleElementReferenceException | FrameworkException e){
            LogUtils.error( BasePage.class,"Failed to enter text into " + elementName + " as element was not visible", e);
        }
    }

    /**
     * method to check whether the element is visible
     * @param element - Web Element Details
     * @param elementName - Name of the Web Element
     * @return - return true or false
     */
    protected boolean isElementVisible(WebElement element, String elementName) {
        return WaitUtils.waitForElementToBeVisible(driver, element) != null;
    }
}
