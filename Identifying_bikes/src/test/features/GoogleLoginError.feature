Feature: Validate Google Login Error
  Scenario: Login with invalid Google account and capture error message
    Given the user logins into the zigwheels
    When the user clicks on login  button
    And the user clicks on the google
    And user switches to another tab
    And the user enters invalid mail id "Rohan@.com"
    Then error message should be displayed