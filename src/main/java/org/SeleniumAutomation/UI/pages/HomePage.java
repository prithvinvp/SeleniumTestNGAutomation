package org.SeleniumAutomation.UI.pages;

import org.SeleniumAutomation.UI.base.BasePage;
import org.SeleniumAutomation.UI.config.ConfigReader;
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

}
