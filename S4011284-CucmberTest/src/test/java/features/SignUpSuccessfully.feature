Feature: User Sign Up
  As a new user
  I want to create an account on DemoBlaze

  Scenario: Sign up successfully with valid credentials
    Given I am on the DemoBlaze home page
    When I click on the Sign up button
    And I enter a unique username and password
    And I click on the Sign up submit button
    Then I should see a successful sign up message