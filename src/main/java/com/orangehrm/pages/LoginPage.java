package com.orangehrm.pages;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {


    private ActionDriver actionDriver;

    private By usernameField = By.name("username");
    private By passwordField = By.cssSelector("input[type='password']");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By errorMessage = By.xpath("//p[text()='Invalid credentials']");

    //Initialize the ActionDriver Object in the constructor by passing Webdriver instance 
    // public LoginPage(WebDriver driver) {
    //     this.actionDriver = new ActionDriver(driver);
    // }


    public LoginPage(WebDriver driver) {
        this.actionDriver = BaseClass.getActionDriver();
    }

    //Method to perform login action
    public void login(String username, String password) {
        actionDriver.enterText(usernameField, username);
        actionDriver.enterText(passwordField, password);
        actionDriver.click(loginButton);
    }

    //Method to get error message is displayed
    public boolean isErrorMessageDisplayed() {
        return actionDriver.isDisplayed(errorMessage);
    }

    //Method to get the text from error message
    public String getErrorMessageText() {
        return actionDriver.getText(errorMessage);
    }

    //Verify if Error message is correct or not
    public boolean verifyErrorMessage(String expectedMessage) {
        return actionDriver.compareText(errorMessage,expectedMessage);

        
    }

    
}
