package pageObjects;

import factory.BaseClass;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class BikesPage extends Basepage {

    Actions actions;
    Logger logger = BaseClass.getLogger();

    public BikesPage(WebDriver driver) {
        super(driver);   //  Basepage initializes driver + wait
        this.actions = new Actions(driver);
    }

    //  LOCATORS
    By newBikesMenu = By.xpath("//span[text()='NEW BIKES']");
    By upcomingBikesLink = By.xpath("//a[text()='Upcoming Bikes']");
    By hondaBrand = By.xpath("//a[text()='Honda']");
    By bikeCards = By.className("p-15");

    //  ACTIONS

    public void hoverNewBikes() {
        logger.info("Hovering NEW BIKES");

        WebElement menu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(newBikesMenu)
        );

        actions.moveToElement(menu).perform();
    }

    public void clickUpcomingBikes() {
        logger.info("Click Upcoming Bikes");

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(upcomingBikesLink)
        );

        element.click();
    }

    public void clickHonda() {

        logger.info("Clicking Honda");

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(hondaBrand)
        );

        //  Scroll into view
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(hondaBrand)
        );

        try {
            element.click();
        } catch (ElementClickInterceptedException e) {

            logger.info("Fallback to JS click");

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", element
            );
        }
    }

    public List<WebElement> getBikeCards() {

        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(bikeCards)
        );
    }

    //  FILTER BIKES UNDER PRICE LIMIT
    public List<String> getBikesUnderLimit(double limit) {

        List<String> result = new ArrayList<>();

        List<WebElement> bikes = getBikeCards();

        for (int i = 0; i < bikes.size(); i++) {

            try {
                //  Re-fetch element for stability
                WebElement b = BaseClass.getDriver()
                        .findElements(bikeCards).get(i);

                String[] arr = b.getText().split("\n");

                if (arr.length < 3) continue;

                String name = arr[0];
                String price = arr[1];
                String launch = arr[2];

                if (price.contains("Lakh")) {

                    //  Safe extraction
                    String num = price.replaceAll("[^0-9.]", "");
                    double p = Double.parseDouble(num);

                    if (p < limit) {

                        result.add(
                                name + " || " + price + " || " + launch
                        );
                    }
                }

            } catch (StaleElementReferenceException e) {

                logger.warn("Stale element, retrying...");
                i--;  //  retry same index

            } catch (Exception e) {

                logger.error("Parsing issue: " + e.getMessage());
            }
        }

        return result;
    }
}
