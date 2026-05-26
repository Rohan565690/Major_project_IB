package factory;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;   // ✅ IMPORTANT
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class BaseClass {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    static Properties p;
    static Logger logger;

    public static WebDriver initilizeBrowser() throws IOException {

        p = getProperties();

        String executionEnv = p.getProperty("execution_env");
        String browser = p.getProperty("browser").toLowerCase();
        String os = p.getProperty("os").toLowerCase();

        // REMOTE EXECUTION
        if (executionEnv.equalsIgnoreCase("remote")) {

            DesiredCapabilities capabilities = new DesiredCapabilities();

            // OS
            switch (os) {
                case "windows":
                    capabilities.setPlatform(Platform.WINDOWS);
                    break;
                case "mac":
                    capabilities.setPlatform(Platform.MAC);
                    break;
                case "linux":
                    capabilities.setPlatform(Platform.LINUX);
                    break;
                default:
                    System.out.println("No matching OS");
                    return null;
            }

            // Browser
            switch (browser) {
                case "chrome":
                    capabilities.setBrowserName("chrome");
                    break;
                case "edge":
                    capabilities.setBrowserName("MicrosoftEdge");
                    break;
                case "firefox":
                    capabilities.setBrowserName("firefox");
                    break;
                default:
                    System.out.println("No matching browser");
                    return null;
            }

            driver.set(new RemoteWebDriver(
                    new URL("http://localhost:4444/wd/hub"), capabilities));

        }

        // LOCAL EXECUTION
        else if (executionEnv.equalsIgnoreCase("local")) {

            switch (browser) {

                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions options = new ChromeOptions();
                    options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                    options.addArguments("--disable-notifications");
                    options.addArguments("--disable-popup-blocking");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--disable-gpu");
                    options.addArguments("--remote-allow-origins=*");
                    options.addArguments("--window-size=1920,1080");
                    options.addArguments("--start-maximized");

                    driver.set(new ChromeDriver(options));
                    break;

                case "edge":
                    WebDriverManager.edgedriver().setup();
                    driver.set(new EdgeDriver());
                    break;

                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver.set(new FirefoxDriver());
                    break;

                default:
                    System.out.println("No matching browser");
                    driver = null;
            }
        }

        // COMMON SETTINGS
        if (getDriver() != null) {
            getDriver().manage().deleteAllCookies();
            getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        }

        return getDriver();
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static Properties getProperties() throws IOException {

        FileReader file = new FileReader(
                System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties");

        p = new Properties();
        p.load(file);
        return p;
    }

    public static Logger getLogger() {
        logger = LogManager.getLogger();
        return logger;
    }

    public static byte[] captureScreenshot() {

        TakesScreenshot ts = (TakesScreenshot) getDriver();
        return ts.getScreenshotAs(OutputType.BYTES);
    }
}
