package com.orangehrm.base;

import org.openqa.selenium.WebDriver;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.io.InputStream;
import java.io.IOException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;

public class BaseClassTest {

    protected static Properties prop;
    protected WebDriver driver;
    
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
    }


    @BeforeMethod
    public void setup() throws IOException {

        System.out.println("Setting up the WebDriver..." + this.getClass().getSimpleName());
        launchBrowser();
        configureBrowser();
        staticWait(2); // Static wait to ensure the page loads before any actions are performed
       
    }

    /* Initialize the Webdriver based on browser defined in
    * config.properties and navigate to the application URL. Also, set implicit wait and maximize the browser window.
    */
    private void launchBrowser() {

        String browser = prop.getProperty("browser");
        System.out.println("Browser from config: " + browser);

        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if(browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);   
        }
       
    }

// Configure the browser settings like implicit wait, maximize window and navigate to URL
    private void configureBrowser() {

         // Implicit wait 
        int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        // Maximize the browser window
        driver.manage().window().maximize();

        // Navigate to the application URL
        try {
            driver.get(prop.getProperty("url"));
        } catch (Exception e) {
           
            System.out.println("Failed to navigate to the URL: " + e.getMessage());
        }
    }
    
    @AfterMethod
    public synchronized void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
               System.out.println("Unable to quit the driver: " + e.getMessage());
            }
        }
    }

    //Driver getter method
    public WebDriver getDriver() {
        return driver;
    }

    //Driver setter method
    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    //Static wait method to be used in tests when necessary
    public void staticWait(int seconds) {

        LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
    }
}
