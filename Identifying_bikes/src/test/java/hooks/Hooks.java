package hooks;

import factory.BaseClass;
import io.cucumber.java.*;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;

import java.io.IOException;
import java.util.Properties;

public class Hooks {

    WebDriver driver;
    Properties p;
    Logger logger = BaseClass.getLogger();

    @Before
    public void setup() throws IOException {

        logger.info("========== TEST EXECUTION STARTED ==========");

        driver = BaseClass.initilizeBrowser();
        logger.info("Browser initialized");

        p = BaseClass.getProperties();
        String appURL = p.getProperty("url");

        driver.get(appURL);

        try {
            Thread.sleep(2000); //  stabilize browser
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logger.info("Navigated to application URL: " + appURL);
    }

//    @AfterStep
//    public void attachScreenshotToReport(Scenario scenario) {
//
//        //  Screenshot captured in memory (NOT saved to folder)
//        TakesScreenshot ts = (TakesScreenshot) driver;
//        byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
//
//        //  Attach screenshot directly to report
//        scenario.attach(
//                screenshot,
//                "image/png",
//                scenario.getName()
//        );
//
//        logger.info("Screenshot attached to report for step");
//
//        if (scenario.isFailed()) {
//            logger.error("STEP FAILED in scenario: " + scenario.getName());
//        }
//    }

//    @After
//    public void tearDown() {
//
//        logger.info("Closing browser");
//
//        if (driver != null) {
//            driver.quit();
//        }
//
//        logger.info("========== TEST EXECUTION FINISHED ==========");
//    }
@After
public void tearDown(Scenario scenario) {

    WebDriver driver = BaseClass.getDriver();

    try {
        if (scenario.isFailed() && driver != null) {

            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", scenario.getName());
        }
    } catch (Exception e) {
        logger.error("Screenshot error: " + e.getMessage());
    }

    if (driver != null) {
        driver.quit();
        BaseClass.getDriver(); // optional safe call
    }

    logger.info("========== TEST EXECUTION FINISHED ==========");
}

}