package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScenarioOutline {

    WebDriver driver;
    @Given("User is on the login page")
    public void userIsOnTheLoginPage() {
        driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }

    @When("User enters username {string} and password{string}")
    public void userEntersUsernameAndPassword(String username, String password) {
        By usernameField = By.xpath("//input[@name='username']");
        By passwordField = By.xpath("//input[@name='password']");
        By submit = By.xpath("//button[text()=' Login ']");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));

        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(submit).click();

    }

    @Then("User should see the message {string}")
    public void userShouldSeeTheMessage(String arg0) {

        By dashboard = By.xpath("//h6[text()='Dashboard']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboard));
        String dash = driver.findElement(dashboard).getText();
        System.out.println(arg0);

        driver.close();
    }
}
