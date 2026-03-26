# Scenario Outline Guide

## What is a Scenario Outline?

A **Scenario Outline** allows you to run the same test scenario multiple times with **different sets of test data**. Instead of writing multiple similar scenarios, you write one scenario template and provide different inputs through an `Examples` table.

## Syntax

```gherkin
Scenario Outline: Login with multiple credentials
  When User enter username "<username>" and password "<password>"
  Then User should see "<result>"

  Examples:
    | username      | password    | result                  |
    | Admin         | admin123    | Dashboard               |
    | admin         | admin123    | Invalid credentials     |
    | Admin         | wrongpass   | Invalid credentials     |
```

## How It Works

1. **Template Step**: Use `<placeholder>` in angle brackets
2. **Examples Table**: Provide data with column headers matching the placeholders
3. **Execution**: Cucumber runs one scenario per row in the Examples table

### Your Example Execution Flow:

```
Test 1: Admin + admin123 → Expects Dashboard
Test 2: admin + admin123 → Expects Invalid credentials
Test 3: Admin + wrongpass → Expects Invalid credentials
Test 4: WrongUser + admin123 → Expects Invalid credentials
Test 5: Admin + admin@123 → Expects Invalid credentials
```

## Key Components

### 1. **Placeholders (Template Variables)**
```gherkin
When User enter username "<username>" and password "<password>"
          ↑                           ↑                        ↑
      Keyword                  Placeholder 1            Placeholder 2
```

These are replaced with values from the Examples table.

### 2. **Examples Table**
```gherkin
Examples:
  | username      | password    | result                  |
  | Admin         | admin123    | Dashboard               |
  | admin         | admin123    | Invalid credentials     |
```

- **Header Row**: Column names must match placeholders exactly
- **Data Rows**: Each row is one test execution
- **Minimum 2 rows**: At least 1 data row + 1 header row

### 3. **Step Definition with Parameters**
```java
@When("User enter username {string} and password {string}")
public void userEnterUsernameAndPassword(String username, String password) {
    // username = "Admin", "admin", "WrongUser", etc.
    // password = "admin123", "wrongpass", etc.
    driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
    driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
}

@Then("User should see {string}")
public void userShouldSee(String expectedResult) {
    // expectedResult = "Dashboard" or "Invalid credentials"
    if (expectedResult.equals("Dashboard")) {
        // Verify dashboard is shown
    } else if (expectedResult.equals("Invalid credentials")) {
        // Verify error message is shown
    }
}
```

## Real-World Example from Your Project

### Feature File (login.feature):
```gherkin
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
```

### Step Definition (OrangeHEMStep.java):
```java
@When("User enter username {string} and password {string}")
public void userEnterUsernameAndPassword(String username, String password) {
    driver.findElement(usernameField).sendKeys(username);
    driver.findElement(passwordField).sendKeys(password);
    driver.findElement(loginButton).click();
}

@Then("User should see {string}")
public void userShouldSee(String expectedResult) {
    if (expectedResult.equals("Dashboard")) {
        // Assert dashboard is visible
    } else if (expectedResult.equals("Invalid credentials")) {
        // Assert error message is visible
    }
}
```

## Benefits of Scenario Outline

✅ **DRY Principle** - Don't Repeat Yourself
```gherkin
❌ Without Scenario Outline:
Scenario: Login with valid Admin
  Given User opens application
  When User enters Admin/admin123
  Then Dashboard is shown

Scenario: Login with invalid credentials
  Given User opens application
  When User enters admin/admin123
  Then Error message shown

Scenario: Login with wrong password
  Given User opens application
  When User enters Admin/wrongpass
  Then Error message shown

✅ With Scenario Outline:
Scenario Outline: Login
  When User enter username "<username>" and password "<password>"
  Then User should see "<result>"

Examples:
  | username  | password  | result        |
  | Admin     | admin123  | Dashboard     |
  | admin     | admin123  | Error         |
  | Admin     | wrongpass | Error         |
```

✅ **Easy to Add More Test Data** - Just add more rows
✅ **Better Readability** - Scenario logic is clear
✅ **Maintainability** - Change once, applies to all rows
✅ **Test Coverage** - Cover multiple scenarios efficiently

## Test Execution Report

When you run tests with Scenario Outline, the report shows:

```
Feature: Login functionality
  Scenario Outline: Login with multiple credentials
    ✓ Examples (Row 1): Admin / admin123 → Dashboard
    ✓ Examples (Row 2): admin / admin123 → Invalid credentials
    ✓ Examples (Row 3): Admin / wrongpass → Invalid credentials
    ✓ Examples (Row 4): WrongUser / admin123 → Invalid credentials
    ✓ Examples (Row 5): Admin / admin@123 → Invalid credentials

Total: 5 Scenarios Passed
```

## Screenshots for Scenario Outline

Your implementation captures screenshots for each row:

```
scenario_outline_Admin_entered.png          → After entering Admin
scenario_outline_admin_entered.png          → After entering admin
scenario_outline_dashboard_success.png      → When dashboard is shown
scenario_outline_error_success.png          → When error is shown
scenario_outline_dashboard_failed.png       → If dashboard check fails
scenario_outline_error_failed.png           → If error check fails
```

## Advanced: Multiple Examples Blocks

You can have multiple `Examples` blocks in one Scenario Outline:

```gherkin
Scenario Outline: Login attempts
  When User enter username "<username>" and password "<password>"
  Then User should see "<result>"

  Examples: Valid Credentials
    | username | password | result    |
    | Admin    | admin123 | Dashboard |

  Examples: Invalid Credentials
    | username | password  | result              |
    | Admin    | wrong     | Invalid credentials |
    | user     | admin123  | Invalid credentials |
```

This runs 3 tests total (1 from first block, 2 from second block).

## Tips & Best Practices

| Tip | Example |
|-----|---------|
| Use descriptive placeholder names | `<username>` not `<u1>` |
| Keep Examples organized | Group similar test cases together |
| Use meaningful row data | Use real-world values |
| Limit rows per block | 5-10 rows, then split into multiple blocks |
| Document complex expectations | Add comments above Examples |
| Use consistent naming | Match placeholder names exactly |

---

**Happy Testing with Scenario Outlines!** 🧪

