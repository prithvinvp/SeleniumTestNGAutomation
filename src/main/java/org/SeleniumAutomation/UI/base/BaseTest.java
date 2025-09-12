package org.SeleniumAutomation.UI.base;

import org.SeleniumAutomation.UI.configs.ConfigReader;
import org.SeleniumAutomation.UI.driver.DriverFactory;
import org.SeleniumAutomation.UI.driver.DriverManager;
import org.SeleniumAutomation.UI.utils.ExtentReportManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class BaseTest {
    protected static WebDriver driver;

    /**
     * Deletes a directory and all its contents recursively.
     * @param directory The directory to delete.
     */
    private static void deleteDirectory(File directory) throws IOException {
        if (!directory.exists()) {
            return;
        }
        File[] allContents = directory.listFiles();
        if (allContents != null) {
            for (File file : allContents) {
                deleteDirectory(file);
            }
        }
        if (!directory.delete()) {
            throw new IOException("Failed to delete the directory: " + directory.getAbsolutePath());
        }
    }

    @BeforeSuite
    public void setupSuite() {
        File reportsDirectory = new File("test-output/reports");
        if (reportsDirectory.exists()) {
            try {
                deleteDirectory(reportsDirectory);
            } catch (IOException e) {
                // Log the exception but don't stop the test suite from running
                System.err.println("Failed to clear reports directory: " + e.getMessage());
            }
        }

        if(reportsDirectory.mkdirs()) {
            ExtentReportManager.setup();
        }else{
            throw new RuntimeException("Failed to create the reports directory.");
        }
    }

    @Parameters("browser")
    @BeforeMethod
    public void setup(@Optional("chrome") String browser) {
        ConfigReader.loadProperties();
        driver = DriverFactory.createDriver(browser);
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("app.maxTimeOut"))));
    }

    @AfterMethod
    public void teardown() {
        // Unload the driver from DriverManager and quit the browser
        if (DriverManager.getDriver() != null) {
            DriverManager.unload();
        }
    }

    @AfterSuite
    public void tearDownSuite() {
        // Flush the report to write all data to the file
        ExtentReportManager.flushReports();
    }
}
