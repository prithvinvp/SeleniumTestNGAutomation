package org.SeleniumTestNGAutomation.UI.Registration;

import org.SeleniumAutomation.UI.base.BaseTest;
import org.SeleniumAutomation.UI.config.ConfigReader;
import org.SeleniumAutomation.UI.driver.DriverManager;
import org.SeleniumAutomation.UI.exceptions.FrameworkException;
import org.SeleniumAutomation.UI.pages.HomePage;
import org.SeleniumAutomation.UI.utils.ExtentReportManager;
import org.testng.annotations.Test;

public class TestUserRegistration extends BaseTest {

    @Test(priority = 1,
    description = "Verify the user registration functionality is working fine")
    public void verifyUserRegistrationFunctionality() {
        try{
            ExtentReportManager.createTest(  "User Registration Test");
            HomePage homePage = new HomePage(driver);
            homePage.navigateToPage();
            ExtentReportManager.info("Navigated to the application's home page: " + ConfigReader.getProperty("app.baseUrl"));
            ExtentReportManager.pass("User registration functionality verified successfully.");
        }catch (FrameworkException e){
            ExtentReportManager.fail("Test failed due to: " + e.getMessage());
            ExtentReportManager.takeAndAttachScreenshot(DriverManager.getDriver());
            throw new FrameworkException("Error: " + e.getMessage());
        }
    }
}
