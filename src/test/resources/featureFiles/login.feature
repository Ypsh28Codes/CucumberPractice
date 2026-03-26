Feature: Login functionality

  Background:
    Given User opens a OrangeHRM webapplication

  Scenario: Login with valid credentials
    When User enter valid username and password
    Then User succefully login and able to see dashboard page

  Scenario: Login with invalid credentials
    When User enter invalid username and password
    Then User should see error message "Invalid credentials"



  Scenario Outline: Login with multiple credentials
    When User enter username "<username>" and password "<password>"
    Then User should see "<result>"


Examples:
      | username      | password    | result                  |
      | Admin         | admin123    | Dashboard               |
      | admin         | admin123    | Invalid credentials     |
      | Admin         | wrongpass   | Invalid credentials     |
      | WrongUser     | admin123    | Invalid credentials     |
      | Admin         | admin@123   | Invalid credentials     |

