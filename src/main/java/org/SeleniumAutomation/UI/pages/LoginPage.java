package org.SeleniumAutomation.UI.pages;

import org.SeleniumAutomation.UI.base.BasePage;
import org.SeleniumAutomation.UI.locators.LoginPageLocators;
import org.SeleniumAutomation.UI.utils.LogUtils;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * method to get the text from the element
     * @return the string
     */
    public String getTextFromElement() {
        try{
            return getText(findElement(LoginPageLocators.ele_registerHeaderText), "Register Section Header");
        }catch(Exception e){
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * method to click on signup button by filling all the required details
     * @param name - required parameter name
     * @param email - required parameter email
     */
    public void signUp(String name, String email) {
        try{
            type(findElement(LoginPageLocators.ele_inputTextBox("name",1)), name, "name input box");
            LogUtils.info(LoginPage.class, "Successfully Entered the name: " + name);

            type(findElement(LoginPageLocators.ele_inputTextBox("email",2)), email, "email input box");
            LogUtils.info(LoginPage.class, "Successfully Entered the Email-Id: " + email);

            click(findElement(LoginPageLocators.ele_buttonClick("signup-button")), "sign up button");
            LogUtils.info(LoginPage.class, "Successfully Clicked on Register Button");
        }catch(Exception e){
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }

    /**
     * method to click on login button by filling all the details
     * @param email - required parameter email
     * @param password - required parameter password
     */
    public void login(String email, String password) {
        try{
            type(findElement(LoginPageLocators.ele_inputTextBox("email",1)), email, "email input box");
            LogUtils.info(LoginPage.class, "Successfully Entered the name: " + email);

            type(findElement(LoginPageLocators.ele_inputTextBox("password",1)), password, "password input box");
            LogUtils.info(LoginPage.class, "Successfully Entered the password ");

            click(findElement(LoginPageLocators.ele_buttonClick("signup-button")), "sign up button");
            LogUtils.info(LoginPage.class, "Successfully Clicked on Login Button");
        }catch(Exception e){
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }

    /**
     * method to get the text from the element
     * @return the string
     */
    public String getTheErrorWhenUseExistingEmail() {
        try{
            return getText(findElement(LoginPageLocators.ele_checkExistingEmailText), "Error for using existing email");
        }catch(Exception e){
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
            return null;
        }
    }
}
