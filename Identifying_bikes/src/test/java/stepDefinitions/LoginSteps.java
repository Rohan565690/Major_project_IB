package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.Logger;
import pageObjects.LoginPage;
import io.cucumber.java.Scenario;


public class LoginSteps {

    Scenario scenario;

    @Before
    public void setScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    LoginPage loginPage;
    Logger logger = BaseClass.getLogger();

    @Given("the user logins into the zigwheels")
    public void the_user_logins_into_the_zigwheels() {

        // ✅ Always use ThreadLocal driver directly
        loginPage = new LoginPage(BaseClass.getDriver());

        logger.info("User launched ZigWheels");

        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");

    }

    @When("the user clicks on login  button")
    public void the_user_clicks_on_login_button() {

        logger.info("Click Login button");
        loginPage.clickLoginButton();
    }

    @When("the user clicks on the google")
    public void the_user_clicks_on_the_google() {

        logger.info("Click Google option");
        loginPage.clickGoogleButton();
    }

    @When("user switches to another tab")
    public void user_switches_to_another_tab() {

        logger.info("Switching to Google tab");
        loginPage.switchToGoogleTab();
    }

    @When("the user enters invalid mail id {string}")
    public void the_user_enters_invalid_mail_id(String email) {

        logger.info("Entering invalid email");
        loginPage.enterEmail(email);
        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");

    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {

        String error = loginPage.getErrorMessage();

        logger.info("Captured Error Message: " + error);

        System.out.println("Error Message: " + error);
        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");
    }
}
