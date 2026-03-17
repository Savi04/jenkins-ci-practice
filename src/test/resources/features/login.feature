Feature: Login feature

  Scenario: Simple login test
    Given user is on login page
    When user enters username and password
    Then login should be successful