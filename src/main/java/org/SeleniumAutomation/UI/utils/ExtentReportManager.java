package org.SeleniumAutomation.UI.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager {
    private static final ExtentReports extent = new ExtentReports();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static final Logger log = LogManager.getLogger(ExtentReportManager.class);

    /**
     * Initializes the ExtentReports and ExtentSparkReporter.
     * This method should be called once before the test suite starts.
     */
    public static void setup() {
        String reportPath = "test-output" + File.separator + "reports" + File.separator;
        String fileName = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath + fileName + ".html");
        spark.config().setDocumentTitle("Automation Test Report");
        spark.config().setReportName("Test Execution Results");
        spark.config().setTheme(Theme.DARK);
        extent.attachReporter(spark);
        LogUtils.info(ExtentReportManager.class,"Extent Reports setup complete.");
    }

    /**
     * Creates a new test entry in the report.
     * This method should be called at the beginning of each test method.
     * @param testName The name of the test to be displayed in the report.
     * @return The created ExtentTest instance.
     */
    public static ExtentTest createTest(String testName) {
        ExtentTest newTest = extent.createTest(testName);
        test.set(newTest);
        LogUtils.info( ExtentReportManager.class,"Created new Extent Test: " + testName);
        return newTest;
    }

    /**
     * Logs an INFO step in the current test.
     * @param message The message to log.
     */
    public static void info(String message) {
        test.get().info(message);
        LogUtils.info(ExtentReportManager.class, "Logged INFO: " + message);
    }

    /**
     * Logs a PASS step in the current test.
     * @param message The message to log.
     */
    public static void pass(String message) {
        test.get().pass(message);
        LogUtils.info(ExtentReportManager.class, "Logged PASS: " + message);
    }

    /**
     * Logs a FAIL step in the current test.
     * @param message The message to log.
     */
    public static void fail(String message) {
        test.get().fail(message);
        LogUtils.info(ExtentReportManager.class, "Logged FAIL: " + message);
    }


    /**
     * Logs a SKIP step in the current test.
     * @param message The message to log.
     */
    public static void skip(String message) {
        test.get().skip(message);
        LogUtils.info(ExtentReportManager.class, "Logged SKIP: " + message);
    }

    /**
     * Takes a screenshot and attaches it to the current test report.
     * @param driver The WebDriver instance.
     */
    public static void takeAndAttachScreenshot(WebDriver driver) {
        try {
            String base64Screenshot = "data:image/png;base64," + ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            test.get().addScreenCaptureFromBase64String(base64Screenshot);
            log.info("Attached screenshot to report.");
        } catch (Exception e) {
            LogUtils.error(ExtentReportManager.class, "Failed to take or attach screenshot.", e);
        }
    }

    /**
     * Flushes the report, writing all test data to the output file.
     * This method should be called once after the test suite completes.
     */
    public static void flushReports() {
        extent.flush();
        LogUtils.info(ExtentReportManager.class, "Extent Reports flushed successfully.");
    }
}
