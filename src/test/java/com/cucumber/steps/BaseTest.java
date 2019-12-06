package com.cucumber.steps;


import com.cucumber.utilities.DriverFactory;
import org.testng.annotations.*;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        DriverFactory.getDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        DriverFactory.destroyDriver();
    }

}