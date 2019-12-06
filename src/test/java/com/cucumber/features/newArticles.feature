Feature: Validate news Article from "The Guardian" website are genuine


  @runOnly
  Scenario: Validate news article are genuine via comparing against other news outlets via google search
    Given I'm on the Guardian news home page
    And get the title of the first article
    When I enter the title in google search
    Then I should see related articles from other resources