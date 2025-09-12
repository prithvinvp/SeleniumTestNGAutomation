package org.SeleniumAutomation.UI.locators;

import org.openqa.selenium.By;

public class HomePageLocators {
    public static By ele_SignInOrLoginButton = By.xpath("//a[@href='/login']");
    public static By ele_loggedInUser = By.xpath("//a[contains(text(),'Logged in as')]/b");
    public static By ele_deleteAccountButton = By.xpath("//a[@href='/delete_account']");
    public static By ele_ConfirmDeletionHeader = By.xpath("//h2[@data-qa='account-deleted']/b");
}
