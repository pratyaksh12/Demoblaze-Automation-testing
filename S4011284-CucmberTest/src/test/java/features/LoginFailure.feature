Feature: User Login Failure
  As a user
  I want to see appropriate error messages when login fails

  Scenario: Login failure with wrong password
    Given I am on the DemoBlaze home page
    When I click on the Log in button
    And I enter valid username and incorrect password
    And I click on the Log in submit button
    Then I should see an error message that password is wrong

  Scenario: Login failure with empty username
    Given I am on the DemoBlaze home page
    When I click on the Log in button
    And I enter an empty username and a valid password for login
    And I click on the Log in submit button
    Then I should see an error message to fill out username and password

  Scenario: Login failure with empty password
    Given I am on the DemoBlaze home page
    When I click on the Log in button
    And I enter a valid username and an empty password for login
    And I click on the Log in submit button
    Then I should see an error message to fill out username and password

