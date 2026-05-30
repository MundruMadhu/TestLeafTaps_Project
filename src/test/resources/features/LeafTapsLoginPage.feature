Feature: Verify LeafTabs Login Functionality

  @smoke
  Scenario Outline: Verify Login LeaftTaps Application With Valid Credentials
    Given User Enter a Valid username "<username>" and Valid Password "<password>"
    When Click on Login button
    Then User Navigates to HomePage

    Examples: 
      | username         | password |
      | demosalesmanager | crmsfa   |
      | DemoCSR          | crmsfa   |

  Scenario Outline: Verify Login LeafTaps Application With Invalid Credentials
    Given User Enter Invalid username "<username>" Invalid password "<password>"
    When Click on Login button
    Then System should an error message "<message>"

    Examples: 
      | username  | password | message                                                    |
      | demosales | crmsfa   | following error occurred during login: User not found.     |
      | DemoCSR   | crsfa    | following error occurred during login: Password incorrect. |

  Scenario: Login LeafTaps Application With Empty Fields
    When Click on Login button
    Then System should displays Mandatory Field error message "username was empty reenter password was empty reenter"
