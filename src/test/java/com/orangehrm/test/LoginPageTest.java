package com.orangehrm.test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.pages.HomePage;
import org.testng.Assert;

public class LoginPageTest extends BaseClass {
    
    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeMethod
    public void setupPages()
    {
        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());
    }

    @Test(dataProvider = "validLoginData",dataProviderClass = DataProviders.class)
    public void verifyValidLoginTest(String username,String password){
        ExtentManager.startTest("Valid Login Test");
        System.out.println("Running testMethod1 on thread :"+Thread.currentThread().getId());
        ExtentManager.logStep("Navigating to login Page entering username and password");
        loginPage.login(username,password);
        ExtentManager.logStep("Verifying Admin Tab is visible or not");
        Assert.assertTrue(homePage.isAdminTabVisible(),"Admin tab should be visible after successful login");
         ExtentManager.logStep("validation successful");
        homePage.logout();
        ExtentManager.logStep("Logged out successfully");
        staticWait(3);
    }

   @Test(dataProvider = "inValidLoginData",dataProviderClass = DataProviders.class)
    public void verifyInvalidLoginTest(String username,String password){
        ExtentManager.startTest("In-valid Login Test!");
        System.out.println("Running testMethod2 on thread: " + Thread.currentThread().getId());
        ExtentManager.logStep("Navigating to Login Page entering username and password");
        loginPage.login(username,password);
        String expectedErrorMessage = "Invalid credentials";
        Assert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMessage),"Invalid Error Message not matched ");
        ExtentManager.logStep("Validation Successful");

    }


}
