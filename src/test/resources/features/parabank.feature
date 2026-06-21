Feature: ParaBank Registration Login and Account Validation

  Scenario: Register a new user login fetch account amount and cleanup test data
    Given user launches ParaBank application
    When user opens the registration page
    And user registers with valid fixed details
    Then user account should be created successfully
    When user logs out from ParaBank
    And user logs in with registered credentials
    Then user should be logged in successfully
    And user should fetch and print the account amount
    And user should capture positive execution screenshot

  Scenario: Login should fail with invalid credentials
    Given user launches ParaBank application
    When user logs in with invalid credentials
    Then user should see login failure message
    And user should capture negative execution screenshot

  Scenario: Registration should fail when mandatory fields are empty
    Given user launches ParaBank application
    When user opens the registration page
    And user submits registration form without entering mandatory details
    Then user should see registration validation errors
