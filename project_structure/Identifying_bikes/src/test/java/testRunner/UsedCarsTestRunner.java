package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/features/usedCarsChennai.feature",
        glue = {"stepDefinitions", "hooks"},
        plugin = {
                "pretty",
                "html:target/reports/usedcars-report.html",
                "json:target/reports/usedcars-report.json",
                "junit:target/reports/usedcars-report.xml"
        },
        monochrome = true
)
public class UsedCarsTestRunner {
}