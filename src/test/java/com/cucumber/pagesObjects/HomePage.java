package com.cucumber.pagesObjects;

import com.cucumber.utilities.PropertyReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;


import java.util.List;

public class HomePage extends BasePage {


    @FindBy(id = "top")
    private List<WebElement> mainContainer;

    @FindBy(css = ".js-headline-text")
    private List<WebElement> firstNewsArticle;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomepageLoaded() {
        return !mainContainer.isEmpty();
    }

    public String getFirstNewsArticleText() {
        String firstNewsText = "";
        try {
            firstNewsText = getText(firstNewsArticle, 0);
        } catch (Exception ex) {
            // ignore
        }
        return firstNewsText;
    }

    public void navigateToSite() {
        driver.get(new PropertyReader().readProperty("baseURL"));
    }

}

