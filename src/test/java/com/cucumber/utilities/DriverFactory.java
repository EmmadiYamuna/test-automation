package com.cucumber.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    protected static WebDriver driver;

    public static void createNewDriverInstance() {

        String browser = new PropertyReader().readProperty("browser");

        // Selecting the driver
        if (browser.equalsIgnoreCase("firefox")) {
            System.setProperty("webdriver.gecko.driver", "src/test/java/resources/drivers/geckodriver");
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
        } else if (browser.equalsIgnoreCase("chrome")) {
            //	 System.setProperty("webdriver.chrome.driver", "src/test/java/resources/drivers/chromedriver.exe");
            System.setProperty("webdriver.chrome.driver", "src/test/java/resources/drivers/chromedriver");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        } else {
            System.out.println("Cannot read browser type: " + browser);
        }
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            createNewDriverInstance();
        }
        return driver;
    }


    public static void destroyDriver() {
        driver.close();
        driver.quit();
        driver = null;
    }
}
