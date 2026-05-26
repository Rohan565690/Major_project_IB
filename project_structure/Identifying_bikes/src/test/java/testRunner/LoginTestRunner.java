package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/features/GoogleLoginError.feature",
        glue = {"stepDefinitions", "hooks"},
        plugin = {
                "pretty",
                "html:target/reports/login-report.html",
                "json:target/reports/login-report.json",
                "junit:target/reports/login-report.xml"
        },
        monochrome = true
)
public class LoginTestRunner {
}
