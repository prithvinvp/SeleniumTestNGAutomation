package org.SeleniumAutomation.UI.pages;

import org.SeleniumAutomation.UI.base.BasePage;
import org.SeleniumAutomation.UI.locators.SignUpPageLocators;
import org.SeleniumAutomation.UI.utils.LogUtils;
import org.openqa.selenium.WebDriver;

public class SignUpPage extends BasePage {
    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    /**
     * method to select the gender
     * @param fieldName - name of the input field
     */
    public void clickOnGender(String fieldName){
        try{
            click(findElement(SignUpPageLocators.ele_input(fieldName)), "Gender Select");
            LogUtils.info(HomePage.class, "Clicked on Gender Select");
        }catch (Exception e){
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }

    /**
     * method to enter the text into the text box
     * @param fieldName - name of the field
     * @param text - text that needs to be entered
     */
    public void enterText(String fieldName, String text){
        try{
            type(findElement(SignUpPageLocators.ele_input(fieldName)), text, "input field");
            LogUtils.info(LoginPage.class, "Successfully Entered the name: " + text);
        }catch(Exception e){
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }

    /**
     * method to get the text from the element
     * @return the string
     */
    public String getTextFromElement() {
        try{
            return getText(findElement(SignUpPageLocators.ele_Header1), "Register Section Header");
        }catch(Exception e){
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * method to select the element from the dropdown
     * @param fieldName - field name to be selected
     * @param text - text to be selected
     */
    public void selectFromDropdown(String fieldName, String text) {
        try{
            selectByVisibleText(findElement(SignUpPageLocators.ele_inputSelect(fieldName)),text,fieldName);
            LogUtils.info(LoginPage.class, "Successfully Selected the value: " + text);
        } catch (Exception e) {
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }

    /**
     * method to click on create button
     */
    public void clickOnCreateAccountButton(){
        try{
           click(findElement(SignUpPageLocators.ele_submitButton), "Create Account Button");
            LogUtils.info(LoginPage.class, "Successfully clicked on create button");
        } catch (Exception e) {
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }

    /**
     * method to get the account creation header text
     * @return - returns the text value
     */
    public String getAccountCreationText(){
        try{
            return getText(findElement(SignUpPageLocators.ele_AccountCreationHeader1), "Account Creation Header");
        } catch (Exception e) {
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * method to click on continue button
     */
    public void clickOnContinueButton(){
        try{
            click(findElement(SignUpPageLocators.ele_continueButton), "Continue Button");
            LogUtils.info(LoginPage.class, "Successfully clicked on Continue Button");
        } catch (Exception e) {
            LogUtils.error(LoginPage.class, "Exception occurred: " + e.getMessage(), e);
        }
    }
}
