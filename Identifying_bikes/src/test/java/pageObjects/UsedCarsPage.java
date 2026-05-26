package pageObjects;

import factory.BaseClass;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class UsedCarsPage extends Basepage {

    Logger logger = BaseClass.getLogger();

    //  LOCATORS
    By chennaiCity = By.xpath("//a[normalize-space()='Chennai']");
    By carModels = By.xpath("//a[@class='fnt-22 zm-cmn-colorBlack n zw-sr-headingPadding clickGtm saveslotno']");

    public UsedCarsPage(WebDriver driver) {
        super(driver);
    }

    //  Select Chennai
    public void selectCityChennai() {

        logger.info("Selecting Chennai city");

        wait.until(
                ExpectedConditions.elementToBeClickable(chennaiCity)
        ).click();
    }

    //  Get Used Car Models
    public List<String> getUsedCarModels() {

        List<String> models = new ArrayList<>();

        //  Wait for elements
        wait.until(ExpectedConditions.presenceOfElementLocated(carModels));

        int size = BaseClass.getDriver().findElements(carModels).size();

        for (int i = 0; i < size; i++) {

            try {
                //  Always use ThreadLocal driver
                WebElement element = BaseClass.getDriver()
                        .findElements(carModels).get(i);

                String text = element.getText();

                if (!text.isEmpty()) {
                    models.add(text);
                }

            } catch (StaleElementReferenceException e) {

                logger.warn("Stale element, retrying...");
                i--;   //  retry same index
            }
        }

        return models;
    }
}
