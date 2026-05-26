package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.Logger;
import pageObjects.BikesPage;
import utilities.ExcelWriter;
import io.cucumber.java.Scenario;

import java.util.List;

public class UpcomingBikesSteps {

    Scenario scenario;

    @Before
    public void setScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    BikesPage bikesPage;
    Logger logger = BaseClass.getLogger();

    @Given("User launches ZigWheels website")
    public void user_launches_zig_wheels_website() {

        //  Direct ThreadLocal usage
        bikesPage = new BikesPage(BaseClass.getDriver());

        logger.info("ZigWheels website launched");
    }

    @When("user clicks on {string}")
    public void user_clicks_on(String option) {

        logger.info("Hovering on: " + option);

        bikesPage.hoverNewBikes();
        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");
    }

    @When("user select on {string}")
    public void user_select_on(String option) {

        logger.info("Selecting option: " + option);

        if (option.equalsIgnoreCase("Upcoming Bikes")) {
            bikesPage.clickUpcomingBikes();
        }
        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");
    }

    @When("user select on manufacturer {string}")
    public void user_select_on_manufacturer(String brand) {

        logger.info("Selecting manufacturer: " + brand);

        if (brand.equalsIgnoreCase("Honda")) {
            bikesPage.clickHonda();
        }
        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");
    }

    @Then("List of upcoming Honda bikes should be displayed")
    public void list_of_upcoming_honda_bikes_should_be_displayed() {

        logger.info("Validating bike list displayed");

        bikesPage.getBikeCards();   //  just validation
    }

    @Then("User should capture bike_name, price,expected launch date and price less than {int} lakh")
    public void user_should_capture_bike_name_price_expected_launch_date_and_price_less_than_lakh(Integer limit) {

        logger.info("Filtering bikes under: " + limit + " lakh");

        List<String> bikes = bikesPage.getBikesUnderLimit(limit);

        String sheetName = "UpcomingBikes";
        int row = 0;

        //  Header
        ExcelWriter.writeData(sheetName, row, 0, "Bike Name");
        ExcelWriter.writeData(sheetName, row, 1, "Price");
        ExcelWriter.writeData(sheetName, row, 2, "Launch Date");

        row++;

        //  Data
        for (String bike : bikes) {

            String[] parts = bike.split("\\|\\|");

            if (parts.length >= 3) {

                ExcelWriter.writeData(sheetName, row, 0, parts[0].trim());
                ExcelWriter.writeData(sheetName, row, 1, parts[1].trim());
                ExcelWriter.writeData(sheetName, row, 2, parts[2].trim());

                row++;
            }
        }

        logger.info("Data written to Excel: " + sheetName);

        System.out.println(" Data saved in Excel → " + sheetName);
    }
}
