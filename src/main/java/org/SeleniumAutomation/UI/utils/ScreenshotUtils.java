package org.SeleniumAutomation.UI.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {
    /**
     * Captures a screenshot of the current browser view and saves it
     * in a dedicated folder named after the test case.
     *
     * @param driver - The WebDriver instance.
     * @param testCaseName - The name of the test case, which will be used
     * to name the screenshot folder.
     */
    public static void captureScreenshot(WebDriver driver, String testCaseName) {
        // Sanitize the test case name by replacing spaces with underscores
        String sanitizedName = testCaseName.replaceAll("\\s+", "_");

        // Define the path to the screenshots directory
        String screenshotsPath = "test-output/screenshots";

        // Create the full directory path for the specific test case
        File screenshotDirectory = new File(screenshotsPath + File.separator + sanitizedName);

        // Check if the directory exists and clear its contents if it does
        if (screenshotDirectory.exists()) {
            try {
                // Deletes all files and subdirectories within the specified directory
                FileUtils.cleanDirectory(screenshotDirectory);
                LogUtils.info(ScreenshotUtils.class, "Cleared old screenshots from folder: " + screenshotDirectory.getAbsolutePath());
            } catch (IOException e) {
                LogUtils.error(ScreenshotUtils.class, "Failed to clear the screenshot directory.", e);
            }
        } else {
            // If the directory doesn't exist, create it
            try{
                if(screenshotDirectory.mkdirs()){
                    LogUtils.info(ScreenshotUtils.class, "Created screenshots folder: " + screenshotDirectory.getAbsolutePath());
                }
            }catch (Exception e){
                LogUtils.error(ScreenshotUtils.class, "Failed to create the screenshot directory.", e);
            }
        }

        // Generate a unique file name using a timestamp
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = sanitizedName + "_" + timestamp + ".png";

        try {
            // Take the screenshot and save it to a temporary file
            File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Define the destination path for the screenshot
            File destinationFile = new File(screenshotDirectory, fileName);

            // Copy the temporary file to the destination
            FileUtils.copyFile(screenshotFile, destinationFile);
            LogUtils.info(ScreenshotUtils.class, "Screenshot saved successfully at: " + destinationFile.getAbsolutePath());

        } catch (IOException e) {
            LogUtils.error(ScreenshotUtils.class, "Failed to capture or save screenshot.", e);
        }
    }
}
