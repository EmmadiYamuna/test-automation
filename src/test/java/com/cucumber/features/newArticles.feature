Feature:  News Articles test


  @runOnly
  Scenario: Confirm news article is valid
    Given I'm on the Guardian news home page
    And get the title of the first article
    When I enter the title in google search
    Then I should see related articles from other resources