package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ScreenshotUtility;

public class LoginPage {
    WebDriver driver;
    ScreenshotUtility screenshotUtility;
    
    // Locators
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.id("loginButton");
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.screenshotUtility = new ScreenshotUtility(driver);
    }
    
    /**
     * Enter username
     */
    public void enterUsername(String username) {
        WebElement usernameElement = driver.findElement(usernameField);
        usernameElement.clear();
        usernameElement.sendKeys(username);
    }
    
    /**
     * Enter password
     */
    public void enterPassword(String password) {
        WebElement passwordElement = driver.findElement(passwordField);
        passwordElement.clear();
        passwordElement.sendKeys(password);
    }
    
    /**
     * Click login button
     */
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
    
    /**
     * Take screenshot on this page
     */
    public void takeScreenshot(String fileName) {
        screenshotUtility.captureScreenshot(fileName);
    }
    
    /**
     * Take screenshot with timestamp
     */
    public void takeScreenshotWithTimestamp() {
        screenshotUtility.captureScreenshot();
    }
}
