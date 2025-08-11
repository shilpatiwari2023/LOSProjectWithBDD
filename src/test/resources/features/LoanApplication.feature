Feature: Loan Application Workflow

  Scenario: Submit a new loan application
    Given user is on the login page
    When user logs in with username "admin" and password "admin123"
    And user navigates to loan application form
    And user fills the form with firstname "John", lastname "Doe", amount "50000"
    Then loan application should be submitted successfully
