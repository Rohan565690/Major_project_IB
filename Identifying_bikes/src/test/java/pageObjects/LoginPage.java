package pageObjects;

import factory.BaseClass;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends Basepage {

    Logger logger = BaseClass.getLogger();

    //  Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    //  LOCATORS
    By loginBtn = By.id("des_lIcon");
    By googleBtn = By.xpath("//span[normalize-space()='Google']");
    By emailField = By.xpath("//input[@type='email']");
    By nextBtn = By.xpath("//span[text()='Next']");
    By errorMsg = By.xpath("//div[contains(@class,'Ekjuhf')]");

    //  Click Login
    public void clickLoginButton() {

        logger.info("Clicking Login button");

        wait.until(ExpectedConditions.elementToBeClickable(loginBtn))
                .click();
    }

    //  Click Google

    public void clickGoogleButton() {

        logger.info("Clicking Google button");

        WebElement google = wait.until(
                ExpectedConditions.visibilityOfElementLocated(googleBtn)
        );
        google.click();
    }


    //  Switch to new Google tab
    public void switchToGoogleTab() {

        logger.info("Switching to Google login tab");

        String parent = BaseClass.getDriver().getWindowHandle();

        //  wait until new tab opens
        wait.until(d -> d.getWindowHandles().size() > 1);

        for (String window : BaseClass.getDriver().getWindowHandles()) {

            if (!window.equals(parent)) {

                BaseClass.getDriver().switchTo().window(window);
                break;
            }
        }
    }

    //  Enter Email
    public void enterEmail(String email) {

        logger.info("Entering email: " + email);

        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField))
                .sendKeys(email);

        wait.until(ExpectedConditions.elementToBeClickable(nextBtn))
                .click();
    }

    //  Get Error Message
    public String getErrorMessage() {

        logger.info("Fetching error message");

        String error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMsg)
        ).getText();

        logger.info("Error Message: " + error);

        return error;
    }
}