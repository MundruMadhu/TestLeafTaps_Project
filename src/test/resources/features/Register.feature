Feature: Register Functionality

  Background: 
    Given user is in Register Page

  Scenario: Register With Mandatory fields
    When User enter valid credentials
      | FirstName       | Madhu              |
      | LastName        | Surendra           |
      | E-mail          | madhu123@gmail.com |
      | Telephone       |         9748372938 |
      | password        |            1234567 |
      | passwordconfirm |            1234567 |
    And clicks on Subscribe radio button
    And accepts privacy policy checkbox
    And user clicks on continue button
    Then User account should be created successful



 