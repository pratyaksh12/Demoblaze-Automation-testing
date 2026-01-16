Feature: User Sign Up Failure
  As a user
  I want to see appropriate error messages when sign up fails

  Scenario: Sign up failure with empty username
    Given I am on the DemoBlaze home page
    When I click on the Sign up button
    And I enter an empty username and a valid password
    And I click on the Sign up submit button
    Then I should see an error message to fill out username and password

  Scenario: Sign up failure with empty password
    Given I am on the DemoBlaze home page
    When I click on the Sign up button
    And I enter a valid username and an empty password
    And I click on the Sign up submit button
    Then I should see an error message to fill out username and password

  Scenario: Sign up failure with existing username
    Given I am on the DemoBlaze home page
    When I click on the Sign up button
    And I enter an existing username and password
    And I click on the Sign up submit button
    Then I should see an error message that user already exists

