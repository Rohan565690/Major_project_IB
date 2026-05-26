package stepDefinitions;

import factory.BaseClass;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.Logger;
import pageObjects.UsedCarsPage;
import pageObjects.HomePage;
import utilities.ExcelWriter;

import java.util.List;

public class UsedCarsSteps {

    Scenario scenario;

    @Before
    public void setScenario(Scenario scenario) {
        this.scenario = scenario;
    }


    UsedCarsPage usedCarsPage;
    HomePage homePage;

    Logger logger = BaseClass.getLogger();

    @Given("the User Opens Application")
    public void the_user_opens_application() {

        logger.info("STEP: User opens the application");

        //  Use ThreadLocal driver directly
        homePage = new HomePage(BaseClass.getDriver());
        usedCarsPage = new UsedCarsPage(BaseClass.getDriver());
        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");
    }

    @Given("the User click on More button")
    public void the_user_click_on_more_button() {

        logger.info("STEP: User clicks on MORE button");

        homePage.navigateToUsedCars();
        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");
    }

    @When("the User chooses City")
    public void the_user_chooses_city() {

        logger.info("STEP: User selects Chennai city");

        usedCarsPage.selectCityChennai();
        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");
    }

    @Then("the User get Used cars list")
    public void the_user_get_used_cars_list() {

        logger.info("STEP: Fetching used car models");

        List<String> cars = usedCarsPage.getUsedCarModels();

        String sheetName = "UsedCars";
        int row = 0;

        // Write header
        ExcelWriter.writeData(sheetName, row, 0, "Car Titles");
        row++;

        //  Write data
        for (String car : cars) {

            if (car != null && !car.trim().isEmpty()) {

                ExcelWriter.writeData(sheetName, row, 0, car);
                row++;

                logger.info("Car found: " + car);
            }
        }
        scenario.attach(BaseClass.captureScreenshot(),
                "image/png", "Home Page");
        logger.info("All used cars written to Excel sheet: " + sheetName);

        System.out.println(" Used cars saved in Excel → " + sheetName);
    }
}