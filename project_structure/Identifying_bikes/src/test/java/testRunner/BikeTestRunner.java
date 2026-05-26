package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/features/upcomingHondaBikes.feature",
        glue = {"stepDefinitions", "hooks"},
        plugin = {
                "pretty",
                "html:target/reports/bike-report.html",
                "json:target/reports/bike-report.json",
                "junit:target/reports/bike-report.xml"
        },
        monochrome = true
)
public class BikeTestRunner {
}