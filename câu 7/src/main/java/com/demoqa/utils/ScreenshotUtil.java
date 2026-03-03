package com.demoqa.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility class for taking and saving screenshots
 */
public class ScreenshotUtil {

    private static final String SCREENSHOT_DIR = "screenshots";

    /**
     * Takes a screenshot and saves it to the screenshots directory
     * 
     * @param driver   WebDriver instance
     * @param testName Name of the test case
     * @return Path to the saved screenshot
     */
    public static String takeScreenshot(WebDriver driver, String testName) {
        try {
            // Create screenshots directory if it doesn't exist
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Generate timestamp for unique filename
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";

            // Take screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            // Define destination
            String destination = SCREENSHOT_DIR + File.separator + fileName;
            File finalDestination = new File(destination);

            // Copy file to destination
            FileUtils.copyFile(source, finalDestination);

            System.out.println("Screenshot saved: " + destination);
            return destination;

        } catch (IOException e) {
            System.err.println("Failed to take screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Takes a screenshot with default naming (using current timestamp)
     * 
     * @param driver WebDriver instance
     * @return Path to the saved screenshot
     */
    public static String takeScreenshot(WebDriver driver) {
        return takeScreenshot(driver, "screenshot");
    }
}
