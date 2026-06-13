package com.orangehrm.test;
import com.orangehrm.base.BaseClass;
import org.testng.annotations.Test;
import org.testng.SkipException;
import com.orangehrm.utilities.ExtentManager;

public class DummyClassTest extends BaseClass{

    @Test
    public void dummyTest() {
        ExtentManager.startTest("DummyTest1 Test");
        System.out.println("This is a dummy test.");

        String expectedTitle = "OrangeHRM";
        String actualTitle = getDriver().getTitle();
        ExtentManager.logStep("verifying the title");
        assert actualTitle.equals(expectedTitle) : "Page title does not contain expected text. Actual: " + actualTitle;
        
        System.out.println("Dummy test completed successfully.");
        ExtentManager.logSkip("This case is skipped");
         //to skip the test, uncomment below line
        throw new SkipException("Skipping the test as part of Testing"); 
    
    }
    
}
