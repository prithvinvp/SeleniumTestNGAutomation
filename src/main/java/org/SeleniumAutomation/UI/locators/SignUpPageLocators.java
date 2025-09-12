package org.SeleniumAutomation.UI.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;

public class SignUpPageLocators {
    public static By ele_submitButton = By.xpath("//button[@data-qa='create-account']");
    public static By ele_Header1 = By.xpath("(//div[@class='login-form']/descendant::b)[1]");
    public static By ele_AccountCreationHeader1 = By.xpath("//h2[@data-qa='account-created']/b");
    public static By ele_continueButton = By.xpath("//a[@data-qa='continue-button']");

    public static By ele_input(String text) {
        return By.xpath(String.format("//input[@id='%s']", text));
    }

    public static By ele_inputSelect(String text) {
        return By.xpath(String.format("//select[@id='%s']", text));
    }
}
