package com.cucumber.pagesObjects;

import com.cucumber.utilities.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class BasePage extends DriverFactory {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getText(List<WebElement> elList) {
        return getText(elList, 0);
    }

    public String getText(List<WebElement> el, int num) {
        try {
            return el.get(num).getText();
        } catch (Exception e) {
            return null;
        }
    }

}