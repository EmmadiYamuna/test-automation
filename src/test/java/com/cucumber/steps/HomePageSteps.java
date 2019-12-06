package com.cucumber.steps;

import com.cucumber.pagesObjects.HomePage;
import com.cucumber.utilities.DriverFactory;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import org.testng.Assert;

public class HomePageSteps extends DriverFactory {

    HomePage homepage = new HomePage(DriverFactory.getDriver());

    private String articleText;

    @Given("I'm on the Guardian news home page")
    public void im_on_the_Guardian_news_home_page() throws Throwable {
        homepage.navigateToSite();
        Assert.assertTrue(homepage.isHomepageLoaded(),"Failed to load the The Guardian Home Page");

    }

    @And("get the title of the first article")
    public String get_the_title_of_the_first_article() {
        articleText = homepage.getFirstNewsArticleText();
        Assert.assertFalse(homepage.getFirstNewsArticleText().isEmpty(),"Unable to fetch the First News article");
        return articleText;
    }

}

