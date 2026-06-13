package com.orangehrm.test;
import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

import org.testng.annotations.Test;

public class DummyClassTest2 extends BaseClass {
  
    @Test
    public void dummyTest2() {
        ExtentManager.startTest("DummyTest1 Test");
        System.out.println("This is a dummy test2.");

        String expectedTitle = "OrangeHRM";
        String actualTitle = getDriver().getTitle();
        ExtentManager.logStep("verifying the title");
        assert actualTitle.equals(expectedTitle) : "Page title does not contain expected text. Actual: " + actualTitle;
        
        System.out.println("Dummy test completed successfully.");
    
    }




    

    
}
