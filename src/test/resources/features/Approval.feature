Feature: Loan Approval

  Scenario: Approve a submitted loan
    Given user is on the login page
    When user logs in with username "admin" and password "admin123"
    And user clicks on approve button
    Then loan should be approved successfully
