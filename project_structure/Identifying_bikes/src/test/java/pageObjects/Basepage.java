package pageObjects;

import factory.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Basepage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    //  Constructor
    public Basepage(WebDriver driver) {

        // Always take driver from ThreadLocal
        this.driver = BaseClass.getDriver();

        // Initialize elements
        PageFactory.initElements(this.driver, this);

        //  Wait
        wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));
    }
}