package com.cucumber.pagesObjects;

import com.cucumber.utilities.DriverFactory;
import com.cucumber.utilities.PropertyReader;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.*;


public class GooglePage extends BasePage {

    @FindBy(css = ".gLFyf.gsfi")
    private WebElement searchBar;

    @FindBy(css = ".Z25Gce")
    private List<WebElement> topResults;

    HomePage homePage = new HomePage(DriverFactory.getDriver());


    public String firstNewArticleText;

    public GooglePage(WebDriver driver) {
        super(driver);

    }

    public void inputSearchText() {
        // fetching window handles and navigating to google
        Set<String> handles = driver.getWindowHandles();
        driver.switchTo().window(handles.toArray()[0].toString());
        firstNewArticleText = homePage.getFirstNewsArticleText();
        driver.switchTo().window(handles.toArray()[1].toString());
        searchBar.sendKeys(firstNewArticleText, Keys.ENTER);
    }

    public void openNewTab() {
        ((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");
    }

    public void switchToNewTab() {
        openNewTab();
        String subWindowHandler = null;
        Set<String> handles = driver.getWindowHandles();
        Iterator<String> iterator = handles.iterator();
        while (iterator.hasNext()) {
            subWindowHandler = iterator.next();
        }
        driver.switchTo().window(subWindowHandler).get(new PropertyReader().readProperty("OtherSourceGoogle"));
    }

    public int searchResults() {
        int common = 0;
        Set<String> handles = driver.getWindowHandles();
        driver.switchTo().window(handles.toArray()[1].toString());
        List<String> nameList = new ArrayList<>();
        for (int i = 0; i <= topResults.size() - 1; i++) {
            nameList.add(topResults.get(i).getText());
        }
        List<String> OtherSourceArticles = new ArrayList<>(Arrays.asList("The Guardian", "BBC", "The Telegraph",
                "The Boston Globe", "BusinessLIVE", "ABC", "7NEWS.com", "The Age"));

        for (int j = 0; j < OtherSourceArticles.size(); j++) {
            if (nameList.contains(OtherSourceArticles.get(j))) {
                common++;
            }
        }
        return common;
    }
}
