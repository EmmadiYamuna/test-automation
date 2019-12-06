package com.cucumber.steps;


import com.cucumber.pagesObjects.GooglePage;
import com.cucumber.utilities.DriverFactory;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.testng.Assert;

public class GooglePageSteps extends DriverFactory {

    GooglePage googlePage = new GooglePage(DriverFactory.getDriver());

    @When("I enter the title in google search")
    public void i_enter_the_title_in_google_search() throws Throwable {

        googlePage.switchToNewTab();
        googlePage.inputSearchText();
        Thread.sleep(10000);
    }

    @Then("I should see related articles from other resources")
    public void i_should_see_related_articles_from_other_resources() {

        int topSearchResults = googlePage.searchResults();
        Assert.assertTrue(topSearchResults >0,"This is Not a Listed in Top Stories in Other " +
                "Outlet Sources ");
    }
}