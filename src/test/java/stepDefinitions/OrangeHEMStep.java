package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ScreenshotUtility;

import java.time.Duration;

public class OrangeHEMStep {

    WebDriver driver;
    ScreenshotUtility screenshotUtility;
    @Given("User opens a OrangeHRM webapplication")
    public void userOpensAOrangeHRMWebapplication() {
        driver = new ChromeDriver();
        screenshotUtility = new ScreenshotUtility(driver);
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        
        // Take screenshot of login page
        screenshotUtility.captureScreenshot("01_login_page_opened");
    }

    @When("User enter valid username and password")
    public void userEnterValidUsernameAndPassword() {
        By username = By.xpath("//input[@name='username']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(username));
        driver.findElement(username).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        
        // Take screenshot before login
        screenshotUtility.captureScreenshot("02_credentials_entered");
        
        driver.findElement(By.xpath("//button[text()=' Login ']")).click();
    }

    @Then("User succefully login and able to see dashboard page")
    public void userSuccefullyLoginAndAbleToSeeDashboardPage() {

        WebElement dashboard=  driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        String dash = dashboard.getText();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
        wait.until(ExpectedConditions.titleIs(dash));

        // Take screenshot of dashboard
        screenshotUtility.captureScreenshot("03_dashboard_displayed");
        
        System.out.println(dash);
    }

    @When("User enter invalid username and password")
    public void userEnterInvalidUsernameAndPassword() {
        By username = By.xpath("//input[@name='username']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(username));
        driver.findElement(username).sendKeys("WrongAdmin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Wrongadmin123");
        
        // Take screenshot with invalid credentials
        screenshotUtility.captureScreenshot("04_invalid_credentials_entered");
        
        driver.findElement(By.xpath("//button[text()=' Login ']")).click();

    }

    @Then("User should see error message {string}")
    public String userShouldSeeErrorMessage(String arg0) {
        By errorMessage = By.xpath("//p[text()='Invalid credentials']");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2000));
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));

        // Take screenshot of error message
        screenshotUtility.captureScreenshot("05_error_message_displayed");
        
        arg0= driver.findElement(errorMessage).getText();
        return arg0;
    }

    @When("User enter username {string} and password {string}")
    public void userEnterUsernameAndPassword(String username, String password) {
        By usernameField = By.xpath("//input[@name='username']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(By.xpath("//input[@name='password']")).clear();
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
        
        // Take screenshot before login
        screenshotUtility.captureScreenshot("scenario_outline_" + username + "_entered");
        
        driver.findElement(By.xpath("//button[text()=' Login ']")).click();
    }

    @Then("User should see {string}")
    public void userShouldSee(String expectedResult) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        if (expectedResult.equals("Dashboard")) {
            // Check if Dashboard is displayed
            try {
                By dashboard = By.xpath("//h6[text()='Dashboard']");
                wait.until(ExpectedConditions.visibilityOfElementLocated(dashboard));
                WebElement dashboardElement = driver.findElement(dashboard);
                assert dashboardElement.isDisplayed() : "Dashboard not displayed";
                screenshotUtility.captureScreenshot("scenario_outline_dashboard_success");
                System.out.println("✓ Dashboard displayed successfully");
            } catch (Exception e) {
                screenshotUtility.captureScreenshot("scenario_outline_dashboard_failed");
                throw new AssertionError("Expected Dashboard to be displayed but it wasn't: " + e.getMessage());
            }
        } else if (expectedResult.equals("Invalid credentials")) {
            // Check if error message is displayed
            try {
                By errorMessage = By.xpath("//p[text()='Invalid credentials']");
                wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
                WebElement errorElement = driver.findElement(errorMessage);
                assert errorElement.isDisplayed() : "Error message not displayed";
                screenshotUtility.captureScreenshot("scenario_outline_error_success");
                System.out.println("✓ Error message displayed successfully: " + errorElement.getText());
            } catch (Exception e) {
                screenshotUtility.captureScreenshot("scenario_outline_error_failed");
                throw new AssertionError("Expected error message but it wasn't displayed: " + e.getMessage());
            }
        } else {
            throw new AssertionError("Unknown expected result: " + expectedResult);
        }
    }
}
