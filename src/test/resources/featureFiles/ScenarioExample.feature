Feature: Login functionality


  @ScenarioEx
  Scenario Outline: Login attempts with different credentials
    Given User is on the login page
    When User enters username "<username>" and password"<password>"
    Then User should see the message "<message>"

    Examples:
      |username |password |message|
      |admin | admin123 | Login successful|
        |user1 | pass123 | Invalid credentials|
