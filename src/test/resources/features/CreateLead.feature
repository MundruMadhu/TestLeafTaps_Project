Feature: Verify Create Lead Functionality

  Scenario Outline: 
    Given User is in LeafTaps Login Page "<username>" "<password>"
    When Click on CRM/SFA link
    Then User Should Navigates to My Home Page
    When Click on Create Lead button
    Then Verify User Navigates to Create Lead Page
    And Enter Details at Mandatory Fields "<CompanyName>" "<FirstName>" "<LastName>"
    When Click on Create Lead submit button
    Then Verify User Navigates to View Lead Page
    Then Verify System Should display Entered of Create Lead Mandatory Details  "<FirstName>"
    When User Click on My Leads button
    And Click On NextPage button
    Then Verify System Should display Mandatory Details at MyLeads Page

    Examples: 
      | username | password | CompanyName  | FirstName | LastName |
      | DemoCSR  | crmsfa   | Infosys      | Ravi      | Shankar  |
      | DemoCSR  | crmsfa   | TechMahindra | Ajay      | Kumar    |
