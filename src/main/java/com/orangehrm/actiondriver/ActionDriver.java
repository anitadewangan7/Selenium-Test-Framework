package com.orangehrm.actiondriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

import org.apache.logging.log4j.Logger;

public class ActionDriver {

    private static WebDriver driver;
    private static WebDriverWait wait;
    public static final Logger logger = BaseClass.logger;

    public ActionDriver(WebDriver driver) {
        this.driver = driver;
        // Access the Properties object from BaseClass
        int waitTime = Integer.parseInt(BaseClass.getProp().getProperty("explicitWait")); //
        this.wait = new WebDriverWait(driver,Duration.ofSeconds(waitTime)); // 30 seconds wait
        logger.info("Webdriver instance is created\n");
}

//Method to click on an element
public void click(By locator) {
    String elementDescription = getElementDescription(locator);
    try {
        applyBorder(locator,"green");
        waitForElementToBeClickable(locator); // Wait for the element to be clickable before clicking
        driver.findElement(locator).click();
        ExtentManager.logStep("Click on element :"+ elementDescription);
        logger.info("clicked an element ---> " + elementDescription);
    } catch (Exception e) { 
        applyBorder(locator,"red");
        ExtentManager.logFailure(BaseClass.getDriver(), "Unable to click element:", elementDescription +"_unable to click ");
        logger.error("Unable to click on element: " + e.getMessage());
    }
}

//Method to enter text into an input field
public void enterText(By locator, String text) {
    try {
       
        // Wait for the element to be visible before entering text
        applyBorder(locator,"green");
        waitForElementToBeVisible(locator);
        WebElement element = driver.findElement(locator);  
        element.clear(); // Clear existing text before entering new text
        element.sendKeys(text);
        logger.info("Entered text on " + getElementDescription(locator) + "---->"+text);
    } catch (Exception e) {   
         applyBorder(locator,"red");       
        logger.error("Unable to enter text into element: " + e.getMessage());
    }
}

//Method to get text from an input field or element
public String getText(By locator) {
    try {
         applyBorder(locator,"green");
        waitForElementToBeVisible(locator); // Wait for the element to be visible before getting text
        return driver.findElement(locator).getText();
    } catch (Exception e) {  
        applyBorder(locator,"red");       
        logger.error("Unable to get text from element: " + e.getMessage());
        return "";    
    }
}

//Method to compare expected and actual text
public boolean compareText(By locator, String expectedText) {
    try {
        waitForElementToBeVisible(locator); // Wait for the element to be visible before comparing text
        String actualText = getText(locator);
        if (actualText.equals(expectedText)) {
             applyBorder(locator,"green");
             logger.info("Text matches. Expected: " + expectedText + ", Actual: " + actualText);
            ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Compare Text", "Text Verified Successfully! "+actualText+ " equals "+expectedText);

            return true;
        } else {    
             applyBorder(locator,"red");
            logger.error("Text does not match. Expected: " + expectedText + ", Actual: " + actualText);
            ExtentManager.logFailure(BaseClass.getDriver(), "Text Comparison Failed!", "Text Comparison Failed! "+actualText+ " not equals "+expectedText);
            return false;
        }
    } catch (Exception e) {
        logger.error("Unable to compare text: " + e.getMessage());
        return false;
    }
}

//Method to check if an element is displayed
public boolean isDisplayed(By locator) {
    try {
        waitForElementToBeVisible(locator);
         applyBorder(locator,"green");
        logger.info("Element is displayed : " + getElementDescription(locator));
        ExtentManager.logStep("Element is displayed : " + getElementDescription(locator));
        ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Element is displayed: ", "Element is displayed: "+getElementDescription(locator));
        return driver.findElement(locator).isDisplayed();
    } catch (Exception e) {
         applyBorder(locator,"red");
        logger.error("Unable to check if element is displayed: " + e.getMessage());
         ExtentManager.logFailure(BaseClass.getDriver(), "Element is not displayed :: ","Element is not displayed :" +getElementDescription(locator));;
        return false;
    }
}
//Wait for page to load completely
public void waitForPageToLoad(int timeoutInSeconds) {
    try {
        wait.withTimeout(Duration.ofSeconds(timeoutInSeconds)).until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
        logger.info("Page loaded successfully.");
    } catch (Exception e) {
        logger.error("Page did not load within " + timeoutInSeconds + " seconds. Exception: " + e.getMessage());
    }
}

//Scroll to an element
public void scrollToElement(By locator) {
    try {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    } catch (Exception e) {
        logger.error("Unable to scroll to element: " + e.getMessage());
    }
}

//Wait for element to be clickable
public void waitForElementToBeClickable(By locator) {    
    try {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    } catch (Exception e ) {
        logger.error("Element not clickable: " + e.getMessage());
    }
}

//Wait for element to be visible
public void waitForElementToBeVisible(By locator) {
    try {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    } catch (Exception e) {
        logger.error("Element not visible: " + e.getMessage());
    }
}


//Method to get the description of an element using By locator 

public String getElementDescription(By locator )
{
    if (driver == null)
        return "driver is null";
    if (locator == null)
        return "locator is null";

    //find the element using the locator 
    try {
        WebElement element = driver.findElement(locator);

        //Get element attributes
        String name = element.getDomAttribute("name");
        String id = element.getDomAttribute("id");
        String text = element.getText();
        String className = element.getDomAttribute("class");
        String placeholder = element.getDomAttribute("placeholder");

        //return the description based on element attributes

   if(isNotEmpty(name))
   {
        return "Element with name : " +name;
   }
   else if(isNotEmpty(id))
   {
        return "Element with id : " +id;
   }
        else if(isNotEmpty(text))
   {
        return "Element with text : " +truncate(text, 50);
   }
   else if (isNotEmpty(className))
   {
         return "Element with className : " + className;
   }
   else if (isNotEmpty(placeholder))
   {
         return "Element with placeholder : " + placeholder;
   }
    } catch (Exception e) {
       logger.error("Unable to describe the elements" + e.getMessage());
       
    }

    return "Unable to decribe the locator ";


}

//utility method to check a String is not Null or empty

private boolean isNotEmpty(String value)
{
    return value!= null && !value.isEmpty();
}

private String truncate(String value,int maxlength)
{
    if(value == null || value.length() <= maxlength)
    {
        return value;
    }
        return value.substring(0,maxlength) + "....";
    
}


//utility method to border an element 
public void applyBorder(By locator,String color)
{
    try {
        WebElement element = driver.findElement(locator);
        String script = "arguments[0].style.border='3px solid "+ color +" ' ";
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript(script, element);
        logger.info("Applied the border with color " + color + " to element "+ getElementDescription(locator));
    } catch (Exception e) {
       logger.warn("Failed to apply the border to an element :"+getElementDescription(locator),e);
    }

}
}