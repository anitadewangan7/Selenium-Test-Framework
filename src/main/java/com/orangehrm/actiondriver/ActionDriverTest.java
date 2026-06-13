package com.orangehrm.actiondriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

public class ActionDriverTest {

    private WebDriver driver;
    private WebDriverWait wait;

    public ActionDriverTest(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,Duration.ofSeconds(30)); // 30 seconds wait
    
}

//Method to click on an element
public void click(By locator) {
    try {
        waitForElementToBeClickable(locator); // Wait for the element to be clickable before clicking
        driver.findElement(locator).click();
    } catch (Exception e) { 
        System.out.println("Unable to click on element: " + e.getMessage());
    }
}

//Method to enter text into an input field
public void enterText(By locator, String text) {
    try {
        waitForElementToBeVisible(locator); // Wait for the element to be visible before entering text
        driver.findElement(locator).clear(); // Clear existing text before entering new text
        driver.findElement(locator).sendKeys(text);
    } catch (Exception e) {          
        System.out.println("Unable to enter text into element: " + e.getMessage());
    }
}

//Method to get text from an input field or element
public String getText(By locator) {
    try {
        waitForElementToBeVisible(locator); // Wait for the element to be visible before getting text
        return driver.findElement(locator).getText();
    } catch (Exception e) {         
        System.out.println("Unable to get text from element: " + e.getMessage());
        return "";    
    }
}

//Method to compare expected and actual text
public boolean compareText(By locator, String expectedText) {
    try {
        waitForElementToBeVisible(locator); // Wait for the element to be visible before comparing text
        String actualText = getText(locator);
        if (actualText.equals(expectedText)) {
             System.out.println("Text matches. Expected: " + expectedText + ", Actual: " + actualText);
            return true;
        } else {    
            System.out.println("Text does not match. Expected: " + expectedText + ", Actual: " + actualText);
            return false;
        }
    } catch (Exception e) {
        System.out.println("Unable to compare text: " + e.getMessage());
        return false;
    }
}

//Method to check if an element is displayed
public boolean isDisplayed(By locator) {
    try {
        waitForElementToBeVisible(locator);
        return driver.findElement(locator).isDisplayed();
    } catch (Exception e) {
        System.out.println("Unable to check if element is displayed: " + e.getMessage());
        return false;
    }
}
//Wait for page to load completely
public void waitForPageToLoad(int timeoutInSeconds) {
    try {
        wait.withTimeout(Duration.ofSeconds(timeoutInSeconds)).until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
        System.out.println("Page loaded successfully.");
    } catch (Exception e) {
        System.out.println("Page did not load within " + timeoutInSeconds + " seconds. Exception: " + e.getMessage());
    }
}

//Scroll to an element
public void scrollToElement(By locator) {
    try {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    } catch (Exception e) {
        System.out.println("Unable to scroll to element: " + e.getMessage());
    }
}

//Wait for element to be clickable
public void waitForElementToBeClickable(By locator) {    
    try {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    } catch (Exception e ) {
        System.out.println("Element not clickable: " + e.getMessage());
    }
}

//Wait for element to be visible
public void waitForElementToBeVisible(By locator) {
    try {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    } catch (Exception e) {
        System.out.println("Element not visible: " + e.getMessage());
    }
}


}