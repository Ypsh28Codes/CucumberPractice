package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtility {
    
    private static final String SCREENSHOT_DIR = "target/screenshots/";
    private WebDriver driver;
    
    public ScreenshotUtility(WebDriver driver) {
        this.driver = driver;
        createScreenshotDirectory();
    }
    
    /**
     * Create screenshot directory if it doesn't exist
     */
    private void createScreenshotDirectory() {
        File directory = new File(SCREENSHOT_DIR);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }
    
    /**
     * Capture screenshot with custom filename
     * @param fileName - Name of the screenshot file
     * @return File object of the screenshot
     */
    public File captureScreenshot(String fileName) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String filePath = SCREENSHOT_DIR + fileName + ".png";
            Files.copy(screenshot.toPath(), Paths.get(filePath));
            System.out.println("Screenshot captured: " + filePath);
            return new File(filePath);
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Capture screenshot with timestamp
     * @return File object of the screenshot
     */
    public File captureScreenshot() {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
        return captureScreenshot("screenshot_" + timestamp);
    }
    
    /**
     * Capture screenshot with scenario name and timestamp
     * @param scenarioName - Name of the scenario
     * @return File object of the screenshot
     */
    public File captureScreenshotWithScenario(String scenarioName) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
        String fileName = scenarioName.replaceAll("[^a-zA-Z0-9_-]", "_") + "_" + timestamp;
        return captureScreenshot(fileName);
    }
    
    /**
     * Get screenshot as byte array (useful for Cucumber reports)
     * @return byte array of the screenshot
     */
    public byte[] captureScreenshotAsBytes() {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot as bytes: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Get screenshot directory path
     * @return path to screenshots directory
     */
    public static String getScreenshotDirectory() {
        return SCREENSHOT_DIR;
    }
}

