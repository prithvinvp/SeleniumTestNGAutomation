package org.SeleniumTestNGAutomation.UI;

import org.SeleniumAutomation.UI.base.BaseTest;
import org.SeleniumAutomation.UI.configs.ConfigReader;
import org.SeleniumAutomation.UI.configs.ExcelDataReader;
import org.SeleniumAutomation.UI.exceptions.FrameworkException;
import org.SeleniumAutomation.UI.pages.HomePage;
import org.SeleniumAutomation.UI.pages.LoginPage;
import org.SeleniumAutomation.UI.pages.SignUpPage;
import org.SeleniumAutomation.UI.utils.AssertionUtils;
import org.SeleniumAutomation.UI.utils.ExtentReportManager;
import org.SeleniumAutomation.UI.utils.ScreenshotUtils;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;

public class TestUserRegistration extends BaseTest {

    /**
     * DataProvider method to read user registration data from an Excel file.
     * @return A 2D Object array with the test data.
     * @throws IOException - it will throw IOException
     */
    @DataProvider(name = "RegisterUser")
    public Object[][] getUserData() throws IOException {
        String filePath = "src/main/resources/Inputs/Excel/Registration.xlsx";
        String sheetName = "Registration";
        return ExcelDataReader.readTestData(filePath, sheetName);
    }

    @Test(priority = 1,
    description = "Verify the user registration functionality is working fine",
    dataProvider = "RegisterUser")
    public void verifyUserRegistrationFunctionality(String Name, String Email, String Title, String Password, String DOB_Day, String DOB_Month, String DOB_Year, String FirstName, String LastName, String Company, String Address, String Address2, String Country, String State, String City, String Zipcode, String Mobile) {
        try{
            HomePage homePage = new HomePage(driver);
            LoginPage loginPage = new LoginPage(driver);
            SignUpPage signUpPage = new SignUpPage(driver);


            ExtentReportManager.createTest(  "Test valid User Registration");

            homePage.navigateToPage();
            ExtentReportManager.info("Navigated to the application's home page: " + ConfigReader.getProperty("app.baseUrl"));

            String pageTitle = homePage.getPageTitle();
            AssertionUtils.verifyEquals(pageTitle,"Automation Exercise", "Actual Title is equal to Expected Title");
            ExtentReportManager.pass("Home Page title: "+pageTitle);

            homePage.clickOnSignUpOrLoginButton();
            ExtentReportManager.info("Clicked on SignUp/Login Button");

            String signInPageTitle = homePage.getPageTitle();
            AssertionUtils.verifyEquals(signInPageTitle, "Automation Exercise - Signup / Login",  "Actual Title is equal to Expected Title");
            ExtentReportManager.pass("Login Page title: "+signInPageTitle);

            String loginPageHeader = loginPage.getTextFromElement();
            AssertionUtils.verifyEquals(loginPageHeader, "New User Signup!", "Actual Header is equal to Expected Header");
            ExtentReportManager.pass("Login Page Registration Section Header: "+signInPageTitle);

            loginPage.signUp(Name, Email);
            ExtentReportManager.info("Entered the Name as: " + Name);
            ExtentReportManager.info("Entered the Email as: " + Email);
            String headerInSignUpPage = signUpPage.getTextFromElement();
            AssertionUtils.verifyEquals(headerInSignUpPage, "Enter Account Information", "Actual Header is equal to Expected Header");
            ExtentReportManager.pass("Sign up page Section Header: "+headerInSignUpPage);

            if(Title.equalsIgnoreCase("Mr")){
                signUpPage.clickOnGender("id_gender1");
                ExtentReportManager.info("Selected Title as: Mr");
            }else{
                signUpPage.clickOnGender("id_gender2");
                ExtentReportManager.info("Selected Title as: Mrs");
            }

            signUpPage.enterText("password",Password);
            ExtentReportManager.info("Entered password into password field");

            signUpPage.selectFromDropdown("days", DOB_Day);
            ExtentReportManager.info("Selected the date as: " + DOB_Day);

            signUpPage.selectFromDropdown("months", DOB_Month);
            ExtentReportManager.info("Selected the month as: " + DOB_Month);

            signUpPage.selectFromDropdown("years", DOB_Year);
            ExtentReportManager.info("Selected the year as: " + DOB_Year);

            signUpPage.clickOnGender("newsletter");
            ExtentReportManager.info("Clicked on the checkbox for newsletter");

            signUpPage.clickOnGender("optin");
            ExtentReportManager.info("Clicked on the checkbox to receive special offers");

            signUpPage.enterText("first_name", FirstName);
            ExtentReportManager.info("Entered firstname into First_Name field: " + FirstName);

            signUpPage.enterText("last_name", LastName);
            ExtentReportManager.info("Entered lastname into Last_Name field: " + LastName);

            signUpPage.enterText("company", Company);
            ExtentReportManager.info("Entered company into Company field: " + Company);

            signUpPage.enterText("address1", Address);
            ExtentReportManager.info("Entered address into Address field: " + Address);

            signUpPage.enterText("address2", Address2);
            ExtentReportManager.info("Entered address into Address2 field: " + Address2);

            signUpPage.selectFromDropdown("country", Country);
            ExtentReportManager.info("Selected country into Country field: " + Country);

            signUpPage.enterText("state", State);
            ExtentReportManager.info("Entered state into State field: " + State);

            signUpPage.enterText("city", City);
            ExtentReportManager.info("Entered city into City field: " + City);

            signUpPage.enterText("zipcode", Zipcode);
            ExtentReportManager.info("Entered zipcode into Zipcode field: " + Zipcode);

            signUpPage.enterText("mobile_number", Mobile);
            ExtentReportManager.info("Entered mobile number into Mobile Number field: " + Mobile);

            signUpPage.clickOnCreateAccountButton();
            ExtentReportManager.info("Clicked on Create Account Button");

            String AccountCreationHeaderText = signUpPage.getAccountCreationText();
            AssertionUtils.verifyEquals(AccountCreationHeaderText, "Account Created!", "Actual Header is equal to Expected Header");
            ExtentReportManager.pass("Sign up page Section Header: "+AccountCreationHeaderText);

            signUpPage.clickOnContinueButton();
            ExtentReportManager.info("Clicked on Continue Button");

            String loggedInUserTitle = homePage.getUserNameTitle();
            AssertionUtils.verifyEquals(loggedInUserTitle, Name, "Actual Header is equal to Expected Header");
            ExtentReportManager.pass("Sign up page Section Header: "+loggedInUserTitle);

            homePage.clickOnDeleteButton();
            ExtentReportManager.info("Clicked on Delete Button");

            String accountDeleteConfirmation = homePage.getAccountDeleteConfirmation();
            AssertionUtils.verifyEquals(accountDeleteConfirmation, "Account Deleted!", "Actual Header is equal to Expected Header");
            ExtentReportManager.pass("Sign up page Section Header: "+accountDeleteConfirmation);

            signUpPage.clickOnContinueButton();
            ExtentReportManager.info("Clicked on Continue Button");

        }catch (FrameworkException e){
            ExtentReportManager.fail("Test failed due to: " + e.getMessage());
            ScreenshotUtils.captureScreenshot(driver, "Verify the user registration functionality is working fine");
            throw new FrameworkException("Error: " + e.getMessage());
        }
    }

    @Test(priority = 2,
    description = "Verify the user registration functionality with existing user")
    public void verifyRegisterUserWithExistingEmail(){
        try{
            HomePage homePage = new HomePage(driver);
            LoginPage loginPage = new LoginPage(driver);

            ExtentReportManager.createTest(  "Test User Registration With Existing Email");

            homePage.navigateToPage();
            ExtentReportManager.info("Navigated to the application's home page: " + ConfigReader.getProperty("app.baseUrl"));

            String pageTitle = homePage.getPageTitle();
            AssertionUtils.verifyEquals(pageTitle,"Automation Exercise", "Actual Title is equal to Expected Title");
            ExtentReportManager.pass("Home Page title: "+pageTitle);

            homePage.clickOnSignUpOrLoginButton();
            ExtentReportManager.info("Clicked on SignUp/Login Button");

            String signInPageTitle = homePage.getPageTitle();
            AssertionUtils.verifyEquals(signInPageTitle, "Automation Exercise - Signup / Login",  "Actual Title is equal to Expected Title");
            ExtentReportManager.pass("Login Page title: "+signInPageTitle);

            String loginPageHeader = loginPage.getTextFromElement();
            AssertionUtils.verifyEquals(loginPageHeader, "New User Signup!", "Actual Header is equal to Expected Header");
            ExtentReportManager.pass("Login Page Registration Section Header: "+signInPageTitle);

            String name = ConfigReader.getProperty("defaultName");
            String email = ConfigReader.getProperty("defaultEmail");
            loginPage.signUp(name, email);
            ExtentReportManager.info("Entered the Name as: " + name);
            ExtentReportManager.info("Entered the Email as: " + email);
            String loginPageHeader2 = loginPage.getTheErrorWhenUseExistingEmail();
            AssertionUtils.verifyEquals(loginPageHeader2, "Email Address already exist!", "Actual Header is equal to Expected Header");
            ExtentReportManager.pass("Login Page Registration Section Header: "+loginPageHeader2);

        }catch (FrameworkException e){
            ExtentReportManager.fail("Test failed due to: " + e.getMessage());
            ScreenshotUtils.captureScreenshot(driver, "Verify the user registration functionality is working fine");
            throw new FrameworkException("Error: " + e.getMessage());
        }
    }
}

//ExtentReportManager.takeAndAttachScreenshot(driver, "HomePage");
//ExtentReportManager.takeAndAttachScreenshot(driver, "NavigateUrl");
