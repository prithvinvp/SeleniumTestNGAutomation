package org.SeleniumAutomation.UI.locators;

import org.openqa.selenium.By;

public class LoginPageLocators {

    public static By ele_registerHeaderText = By.xpath("//div[@class='signup-form']/h2");
    public static By ele_checkExistingEmailText = By.xpath("//form[@action='/signup']/p");

    public static By ele_inputTextBox(String name, int index){
        return By.xpath(String.format("(//input[@name='%s'])[%d]", name , index));
    }

    public static By ele_buttonClick(String name){
        return By.xpath(String.format("//button[@data-qa='%s']", name));
    }
}
