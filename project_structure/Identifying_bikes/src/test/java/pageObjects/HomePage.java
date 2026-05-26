package pageObjects;

import factory.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebDriver;

public class HomePage extends Basepage {

    Actions actions;

    //  Constructor
    public HomePage(WebDriver driver) {
        super(driver);
        this.actions = new Actions(this.driver);   //  use thread-safe driver
    }

    //  Locators
    By newBikes = By.xpath("//*[text()='NEW BIKES']");
    By upcomingBikes = By.xpath("//*[text()='Upcoming Bikes']");
    By moreOption = By.xpath("//span[text()='MORE']");
    By usedCars = By.xpath("//a[text()='Used Cars']");
    By loginBtn = By.xpath("//*[@id='des_lIcon']");

    //  Click NEW BIKES
    public void clickNewBikes() {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(newBikes)
        );
        element.click();
    }

    //  Click Upcoming Bikes
    public void clickUpcomingBikes() {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(upcomingBikes)
        );
        element.click();
    }

    //  Click Login
    public void clickLogin() {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(loginBtn)
        );
        element.click();
    }

    //  Navigate to Used Cars
    public void navigateToUsedCars() {

        //  Hover on MORE
        WebElement more = wait.until(
                ExpectedConditions.visibilityOfElementLocated(moreOption)
        );

        actions.moveToElement(more).perform();

        //  Click Used Cars
        WebElement usedCarsLink = wait.until(
                ExpectedConditions.elementToBeClickable(usedCars)
        );

        usedCarsLink.click();
    }
}