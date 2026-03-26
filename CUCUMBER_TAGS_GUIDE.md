# Cucumber Tags Guide

## What are Tags?

**Tags** are labels you can assign to scenarios, scenario outlines, or features to categorize and selectively run tests. Tags help you organize your test suite and run specific groups of tests.

## How to Apply Tags

### 1. **Tag Syntax**
Tags start with `@` and can contain letters, numbers, underscores, and hyphens.

```gherkin
@smoke
Scenario: Login with valid credentials

@regression @critical
Scenario Outline: Login with multiple credentials
```

### 2. **Where to Place Tags**
- **Before Scenario**: Applies to that specific scenario
- **Before Feature**: Applies to all scenarios in the feature
- **Before Scenario Outline**: Applies to all examples in the outline

```gherkin
Feature: Login functionality

  @smoke
  Scenario: Login with valid credentials

  @regression
  Scenario: Login with invalid credentials

  @smoke @regression @critical
  Scenario Outline: Login with multiple credentials
    # This scenario outline has all three tags
```

## Tag Expressions in Runner Class

### 1. **Basic Tag Selection**
```java
@CucumberOptions(
    tags = "@smoke"  // Run only scenarios tagged with @smoke
)
```

### 2. **Multiple Tags (OR condition)**
```java
@CucumberOptions(
    tags = "@smoke or @regression"  // Run scenarios with @smoke OR @regression
)
```

### 3. **Multiple Tags (AND condition)**
```java
@CucumberOptions(
    tags = "@smoke and @critical"  // Run scenarios with BOTH @smoke AND @critical
)
```

### 4. **Exclude Tags**
```java
@CucumberOptions(
    tags = "not @slow"  // Run all scenarios EXCEPT those tagged with @slow
)
```

### 5. **Complex Expressions**
```java
@CucumberOptions(
    tags = "@smoke and not @broken"  // Run @smoke tests that are not @broken
)
```

## Common Tag Patterns

### 1. **Test Types**
```gherkin
@smoke        # Quick sanity checks
@regression   # Full regression suite
@integration  # Integration tests
@unit         # Unit tests
@end-to-end   # Complete workflow tests
```

### 2. **Priority Levels**
```gherkin
@critical     # Must pass before release
@high         # Important features
@medium       # Standard features
@low          # Nice-to-have features
```

### 3. **Test Status**
```gherkin
@wip          # Work in progress
@broken       # Known to fail
@flaky        # Intermittent failures
@skip         # Temporarily disabled
```

### 4. **Environment Specific**
```gherkin
@dev          # Development environment
@staging      # Staging environment
@prod         # Production environment
```

## Your Current Setup

### Feature File (login.feature):
```gherkin
Feature: Login functionality

  Background:
    Given User opens a OrangeHRM webapplication

  Scenario: Login with valid credentials
    # No tags - will NOT run with @ScenarioEx

  Scenario: Login with invalid credentials
    # No tags - will NOT run with @ScenarioEx

  @ScenarioEx
  Scenario Outline: Login with multiple credentials
    # Tagged with @ScenarioEx - WILL run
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

### Runner Class (HRMRunner.java):
```java
@CucumberOptions(
    features = "src/test/resources/featureFiles",
    glue = "stepDefinitions",
    tags = "@ScenarioEx",  // Only runs scenarios tagged with @ScenarioEx
    plugin = { /* ... */ }
)
```

### What Happens When You Run Tests:
- ✅ **Scenario Outline** will run (has @ScenarioEx tag)
- ❌ **Login with valid credentials** will NOT run (no tag)
- ❌ **Login with invalid credentials** will NOT run (no tag)

## Advanced Tag Examples

### 1. **Multiple Runner Classes**
Create different runners for different test suites:

```java
// SmokeTests.java
@CucumberOptions(
    tags = "@smoke",
    // ...
)

// RegressionTests.java
@CucumberOptions(
    tags = "@regression",
    // ...
)

// AllTests.java
@CucumberOptions(
    tags = "",  // Empty = run all scenarios
    // ...
)
```

### 2. **Tag Inheritance**
Tags on features apply to all scenarios:

```gherkin
@regression
Feature: User Management

  Scenario: Create user    # Inherits @regression
  Scenario: Delete user    # Inherits @regression

  @smoke
  Scenario: Login user     # Has both @regression and @smoke
```

### 3. **Command Line Tag Override**
Override tags from command line:

```bash
# Run only smoke tests
mvn test -Dcucumber.filter.tags="@smoke"

# Run smoke and regression
mvn test -Dcucumber.filter.tags="@smoke or @regression"

# Run all except broken tests
mvn test -Dcucumber.filter.tags="not @broken"
```

## Best Practices

### ✅ **Do:**
- Use consistent tag naming conventions
- Group related scenarios with tags
- Use tags for CI/CD pipeline stages
- Document your tag strategy
- Keep tag names descriptive and lowercase

### ❌ **Don't:**
- Use too many tags per scenario (max 3-4)
- Use generic tags like @test or @scenario
- Mix different tag purposes (priority + environment)
- Forget to update tags when scenarios change

### **Recommended Tag Strategy:**
```gherkin
# Test Type + Priority + Environment
@smoke @critical @dev
Scenario: Critical login functionality

@regression @high @staging
Scenario: User registration

@integration @medium @prod
Scenario: Payment processing
```

## Running Tests with Tags

### **Gradle Command Line:**
```bash
# Run smoke tests
./gradlew test -Dcucumber.filter.tags="@smoke"

# Run critical tests
./gradlew test -Dcucumber.filter.tags="@critical"

# Run tests that are smoke AND critical
./gradlew test -Dcucumber.filter.tags="@smoke and @critical"

# Run all tests except broken ones
./gradlew test -Dcucumber.filter.tags="not @broken"
```

### **Maven Command Line:**
```bash
# Similar syntax for Maven
mvn test -Dcucumber.filter.tags="@smoke"
```

## Tag Expression Reference

| Expression | Meaning | Example |
|------------|---------|---------|
| `@tag` | Scenarios with this tag | `@smoke` |
| `@tag1 or @tag2` | Either tag | `@smoke or @regression` |
| `@tag1 and @tag2` | Both tags | `@smoke and @critical` |
| `not @tag` | Exclude this tag | `not @broken` |
| `(expr1) and (expr2)` | Group expressions | `(@smoke or @critical) and not @broken` |

---

**Happy Testing with Tags!** 🏷️

