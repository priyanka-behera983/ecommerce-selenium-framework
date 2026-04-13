Feature: Login functionality

  Scenario: Valid login
    Given user is on login page
    When user enters username and password
    And clicks login button
    Then user should navigate to home page