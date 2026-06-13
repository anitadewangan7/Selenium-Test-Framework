package com.orangehrm.base;

import org.openqa.selenium.WebDriver;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.io.InputStream;
import java.io.IOException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;
import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.LoggerManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {

    protected static Properties prop;
    // protected static WebDriver driver;
    // private static ActionDriver actionDriver;

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
    protected ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);
    public static final Logger logger = LoggerManager.getLogger(BaseClass.class);
    

    public SoftAssert getSoftAssert()
    {
        return softAssert.get();
    }

    @BeforeSuite
    public void loadConfig() throws IOException {
        // Load the configuration file
       prop = new Properties();
        InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties");
        if(input == null) {
                System.out.println("Sorry, unable to find config.properties");
                return;
            }
        prop.load(input);
        logger.info("config.properties file loaded");

        //start the Extent Report
        ExtentManager.getReporter();
    }


    


    @BeforeMethod
    public synchronized void setup() throws IOException {

        System.out.println("Setting up the WebDriver..." + this.getClass().getSimpleName());
        launchBrowser();
        configureBrowser();
        staticWait(2); // Static wait to ensure the page loads before any actions are performed
       
        logger.info("Webdriver initialized and browser is maximized");
        logger.trace("This is a Trace message");
		logger.error("This is a error message");
		logger.debug("This is a debug message");
		logger.fatal("This is a fatal message");
		logger.warn("This is a warm message");

        //Initialize the actionDriver only once 
        // if(actionDriver.get()==null)
        // {
        //    actionDriver = new ActionDriver(driver.get());
        //   logger.info("ActionDriver instance is initialized");
        // }

        actionDriver.set(new ActionDriver(getDriver()));
        logger.info("ActionDriver initialized for thread : "+Thread.currentThread().getId());
       
    }

    /* Initialize the Webdriver based on browser defined in
    * config.properties and navigate to the application URL. Also, set implicit wait and maximize the browser window.
    */
    private synchronized void launchBrowser() {

        String browser = prop.getProperty("browser");
        System.out.println("Browser from config: " + browser);

        if(browser.equalsIgnoreCase("chrome")) {
            //driver = new ChromeDriver();
            ChromeOptions options = new ChromeOptions();
		    options.addArguments("--headless", "--disable-gpu", "--window-size=1920,1080");
            driver.set(new ChromeDriver());
            ExtentManager.registerDriver(getDriver());
            logger.info("Chrome Webdriver is initialized");
        } else if(browser.equalsIgnoreCase("firefox")) {
            //driver = new FirefoxDriver();
            FirefoxOptions options = new FirefoxOptions();
		    options.addArguments("-headless");
            driver.set(new FirefoxDriver());
            ExtentManager.registerDriver(getDriver());
            logger.info("firefox Webdriver is initialized");
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);   
        }
       
    }

// Configure the browser settings like implicit wait, maximize window and navigate to URL
    private synchronized void configureBrowser() {

         // Implicit wait 
        int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
       getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        // Maximize the browser window
       getDriver().manage().window().maximize();

        // Navigate to the application URL
        try {
            getDriver().get(prop.getProperty("url"));
        } catch (Exception e) {
           
            logger.info("Failed to navigate to the URL: " + e.getMessage());
        }
    }
    
    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            try {
                getDriver().quit();
            } catch (Exception e) {
               logger.info("Unable to quit the driver: " + e.getMessage());
            }
        }
        logger.info("Webdriver instance is closed");
        driver.remove();
        actionDriver.remove();
        //driver = null;
        //actionDriver = null;
        ExtentManager.endTest();

    }

    //Getter method for Properties object
    public static Properties getProp() {
        return prop;    
    }


    // //Driver getter method
    // public WebDriver getDriver() {
    //     return driver;
    // }

    // //Driver setter method
    public void setDriver(ThreadLocal<WebDriver> driver) {
        this.driver = driver;
    }

    //getter method for webdriver
    public static WebDriver getDriver()
    {
        if (driver.get() == null)
        {
            System.out.println("Webdriver is not initialized");
            throw new IllegalStateException();
        }
        return driver.get();
    }

    //getter method for webdriver
    public static ActionDriver getActionDriver()
    {
        if (actionDriver.get() == null)
        {
            System.out.println("ActionDriver is not initialized");
            throw new IllegalStateException("ActionDriver is not initialized");
        }
        return actionDriver.get();
    }

    //Static wait method to be used in tests when necessary
    public void staticWait(int seconds) {
        LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
    }
}
