Feature: User Login
  As a registered user
  I want to log in to my DemoBlaze account

  Scenario: Login successfully with correct credentials
    Given I am on the DemoBlaze home page
    When I click on the Log in button
    And I enter valid username and password
    And I click on the Log in submit button
    Then I should see my username displayed on the page

