package org.SeleniumAutomation.UI.pages;

import org.SeleniumAutomation.UI.base.BasePage;
import org.SeleniumAutomation.UI.configs.ConfigReader;
import org.SeleniumAutomation.UI.locators.HomePageLocators;
import org.SeleniumAutomation.UI.utils.LogUtils;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * method to navigate to home page
     */
    public void navigateToPage() {
        try{
            String url = ConfigReader.getProperty("app.baseUrl");
            if (url != null) {
                driver.get(url);
                LogUtils.info(HomePage.class, "Navigated to login page at: " + url);
            }else {
                LogUtils.info(HomePage.class, "Application URL not found in config.properties.");
            }
        }catch(Exception e){
            LogUtils.error(HomePage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }

    /**
     * method to get the page title
     * @return - returns the page title
     */
    public String getPageTitle() {
        try {
            String title = driver.getTitle();
            LogUtils.info(HomePage.class, "Title of the page: " + title);
            return title;
        }catch(Exception e){
            LogUtils.error(HomePage.class, "Exception occurred: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * method to click on sign up or login button
     */
    public void clickOnSignUpOrLoginButton() {
        try{
            click(findElement(HomePageLocators.ele_SignInOrLoginButton), "Sign Up/login Button");
            LogUtils.info(HomePage.class, "Clicked on Sign Up Button");
        }catch (Exception e){
            LogUtils.error(HomePage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }

    /**
     * method to get the username title
     * @return - returns the username
     */
    public String getUserNameTitle(){
        try{
           return getText(findElement(HomePageLocators.ele_loggedInUser),"Logged In User");
        } catch (Exception e) {
            LogUtils.error(HomePage.class, "Exception occurred: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * method to click on sign up or login button
     */
    public void clickOnDeleteButton() {
        try{
            click(findElement(HomePageLocators.ele_deleteAccountButton), "Delete Button");
            LogUtils.info(HomePage.class, "Clicked on Delete Button");
        }catch (Exception e){
            LogUtils.error(HomePage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }

    /**
     * method to get the confirmation of delete
     * @return - returns the text
     */
    public String getAccountDeleteConfirmation(){
        try{
            return getText(findElement(HomePageLocators.ele_ConfirmDeletionHeader),"Delete Confirmation Header");
        } catch (Exception e) {
            LogUtils.error(HomePage.class, "Exception occurred: " + e.getMessage(), e);
            return null;
        }
    }
}
