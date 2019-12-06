package com.cucumber.steps;


import com.cucumber.pagesObjects.GooglePage;
import com.cucumber.utilities.DriverFactory;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.testng.Assert;

public class GooglePageSteps extends DriverFactory {

    GooglePage gp = new GooglePage(DriverFactory.getDriver());

    @When("I enter the title in google search")
    public void i_enter_the_title_in_google_search() throws Throwable {

        gp.switchToNewTab();
        gp.inputSearchText();
        Thread.sleep(10000);
    }

    @Then("I should see related articles from other resources")
    public void i_should_see_related_articles_from_other_resources() {
        Assert.assertTrue(gp.searchResults().size()>0, "News Article is NOT a Valid article");

    }
}

