Feature: Document Upload

  Scenario: Upload KYC Document
    Given user is on the login page
    When user logs in with username "admin" and password "admin123"
    And user uploads document with path "C:/docs/kyc.pdf"
    Then document should be uploaded successfully