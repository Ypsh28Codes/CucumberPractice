package runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber .class)
@CucumberOptions(
       features = "src/test/resources/featureFiles",
        glue = "stepDefinitions",
        tags = "@ScenarioEx",
        plugin = {
            "pretty",
            "html:target/cucumber-report.html",
            "json:target/cucumber-report.json",
            "junit:target/cucumber-report.xml"
        },
        monochrome = true

)
public class HRMRunner {
}
