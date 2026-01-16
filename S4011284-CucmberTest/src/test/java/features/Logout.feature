Feature: User Logout
  As a logged in user
  I want to log out of my DemoBlaze account

  Scenario: Logout successfully
    Given I am logged in to DemoBlaze
    When I click on the Log out button
    Then I should see the Sign up button displayed

