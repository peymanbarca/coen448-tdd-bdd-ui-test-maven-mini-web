# COEN448_Workshop11: Capstone Discovery Application

A comprehensive testing workshop demonstrating three distinct testing methodologies: **TDD (Test-Driven Development)**, **BDD (Behavior-Driven Development)**, and **UI Testing**. This project showcases how to integrate multiple testing approaches in a single Maven-based Java application.

---

## Table of Contents
- [Overview](#overview)
- [Testing Methodologies](#testing-methodologies)
  - [TDD - Test-Driven Development](#tdd---test-driven-development)
  - [BDD - Behavior-Driven Development](#bdd---behavior-driven-development)
  - [UI Testing](#ui-testing)
- [Project Structure](#project-structure)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)

---

## Overview

This workshop demonstrates best practices in software testing by implementing three complementary testing approaches on a Capstone Discovery application (a Spark-based web server with a discovery interface).

**Technologies Used:**
- **Java 17** - Programming language
- **Maven** - Build and dependency management
- **JUnit 5** - Unit testing framework
- **Cucumber 7** - BDD framework
- **Selenium 4** - UI automation
- **Spark** - Lightweight Web framework

---

## Testing Methodologies

### 1. **TDD - Test-Driven Development**

#### Purpose & Role
TDD is a software development approach where tests are written **before** the actual implementation code. It follows the "Red-Green-Refactor" cycle:
- **Red**: Write a failing test
- **Green**: Write minimal code to pass the test
- **Refactor**: Improve code quality while keeping tests passing

#### Use Case in This Project
- Unit tests for business logic and services
- Located in: `src/test/java/com/capstone/discovery/service/CapstoneServiceTest.java`
- Tests the `CapstoneService` class which handles capstone data retrieval and filtering

#### Related Tools & Frameworks

| Tool | Version | Purpose |
|------|---------|---------|
| **JUnit 5 (Jupiter)** | 5.10.0 | Core unit testing framework |
| **JUnit Platform** | 1.10.0 | Test discovery and execution |
| **Assertions** | JUnit 5 | Assert library for test validations |

#### Example Test Structure
```java
@Test
void testSearchCapstoneById() {
    CapstoneService service = new CapstoneService();
    Capstone result = service.getCapstoneById("1");
    assertNotNull(result);
    assertEquals("1", result.getId());
}
```

#### Test Execution
```bash
mvn test -Dtest=CapstoneServiceTest
```

#### Reports
- Surefire reports: `target/surefire-reports/`
- Test output: Console output during `mvn test`

---

### 2. **BDD - Behavior-Driven Development**

#### Purpose & Role
BDD bridges the gap between technical developers and non-technical stakeholders by writing tests in **plain English**. It focuses on user behavior and system requirements rather than implementation details.

#### Use Case in This Project
- End-to-end behavior testing using Gherkin language (Given-When-Then syntax)
- Feature files: `src/test/resources/features/discovery.feature` and `propagation.feature`
- Tests complete user workflows and system interactions
- Located in: `src/test/java/com/capstone/discovery/bdd/`

#### Related Tools & Frameworks

| Tool | Version | Purpose |
|------|---------|---------|
| **Cucumber** | 7.14.0 | BDD testing framework |
| **JUnit Platform** | 1.10.0 | Test execution platform |
| **Gherkin** | Native to Cucumber | Plain English test syntax |

#### Feature File Example
```gherkin
Feature: Capstone Discovery
  As a user
  I want to search for capstones by ID
  So that I can find relevant capstone information

  Scenario: Search for existing capstone
    Given the project "1" exists in the registry
    When I enter "1" into the search interface
    Then the browser should display location "Building A - Lab 101"
```

#### Step Definitions
Step definitions map Gherkin sentences to Java code:
```java
@Given("the project {string} exists in the registry")
public void verifyDataExists(String projectId) {
    // Step implementation
}

@When("I enter {string} into the search interface")
public void performSearch(String projectId) {
    // Step implementation
}

@Then("the browser should display location {string}")
public void verifyLocation(String expectedLocation) {
    // Step implementation
}
```

#### Test Execution
```bash
mvn clean test -Dtest=RunCucumberTest
or
mvn clean verify
```
Note that mvn clean verify run up to the verify phase and run integration tests, including packaging. is a more complete command than mvn clean test which runs only up to the test phase and usually executes unit tests.

#### Reports
- **HTML Report**: `target/cucumber-reports/index.html`
- **JSON Report**: `target/cucumber.json` (used for report generation)
- Contains: Scenario results, step details, execution time, status (Passed/Failed/Skipped)

#### Configuration
- **Glue Path**: `com.capstone.discovery.bdd` (package containing step definitions)
- **Feature Files**: `src/test/resources/features/`
- **Plugins**: JSON for data, HTML for reporting

---

### 3. **UI Testing**

#### Purpose & Role
UI Testing validates that the user interface works correctly from an end-user perspective. It tests the actual rendered web application, user interactions, and visual elements.

#### Use Case in This Project
- Automated UI testing using Selenium WebDriver
- Tests the web interface at `http://localhost:8080`
- Located in: `src/test/java/com/capstone/discovery/ui/SeleniumUITest.java`
- Tests user interactions like clicking buttons, entering data, verifying page elements

#### Related Tools & Frameworks

| Tool | Version | Purpose |
|------|---------|---------|
| **Selenium WebDriver** | 4.13.0 | Browser automation framework |
| **WebDriver Manager** | 5.5.3 | Automatic WebDriver management |
| **Chrome WebDriver** | Auto-managed | Browser driver for automation |
| **JUnit 5** | 5.10.0 | Test framework for UI tests |

#### Example UI Test Structure
```java
@Test
void testSearchInterface() {
    WebDriver driver = new ChromeDriver();
    driver.get("http://localhost:8080");
    
    // Interact with UI elements
    WebElement searchBox = driver.findElement(By.id("search-input"));
    searchBox.sendKeys("1");
    
    WebElement searchBtn = driver.findElement(By.id("search-btn"));
    searchBtn.click();
    
    // Assert results
    WebElement result = driver.findElement(By.id("result"));
    assertEquals("Building A - Lab 101", result.getText());
    
    driver.quit();
}
```

#### Test Execution
```bash
mvn test -Dtest=SeleniumUITest
```

#### Browser Configuration
- **Browser**: Chrome (headless mode for CI/CD)
- **Mode**: Headless (no GUI) for automated testing
- **WebDriver Management**: Automatic driver download via WebDriver Manager

#### Reports
- Surefire reports: `target/surefire-reports/`
- Test output: Console output during `mvn test`

---

## Project Structure

```
COEN448_Workshop11/
├── src/
│   ├── main/
│   │   ├── java/com/capstone/discovery/
│   │   │   ├── App.java              # Main Spark web application
│   │   │   ├── model/                # Domain models
│   │   │   └── service/              # Business logic
│   │   └── resources/
│   │       ├── capstones.csv         # Test data
│   │       └── public/               # Static web files
│   │           ├── index.html
│   │           ├── css/
│   │           └── js/
│   └── test/
│       ├── java/com/capstone/discovery/
│       │   ├── service/
│       │   │   └── CapstoneServiceTest.java      # TDD Tests
│       │   ├── bdd/
│       │   │   ├── RunCucumberTest.java          # BDD Runner
│       │   │   ├── CapstoneSteps.java            # Step definitions
│       │   │   └── StepDefinitions.java          # Additional steps
│       │   └── ui/
│       │       └── SeleniumUITest.java           # UI Tests
│       └── resources/
│           └── features/
│               ├── discovery.feature             # BDD scenarios
│               └── propagation.feature           # BDD scenarios
├── pom.xml                            # Maven configuration
└── README.md                          # This file
```

---

## Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Suite

**TDD Tests Only:**
```bash
mvn test -Dtest=CapstoneServiceTest
```

**BDD Tests Only:**
```bash
mvn test -Dtest=RunCucumberTest
```

**UI Tests Only:**
```bash
mvn test -Dtest=SeleniumUITest
```

### Run with Full Verification
```bash
mvn clean verify
```
This runs all tests and generates reports.

---

## Test Reports

### TDD Reports
- **Location**: `target/site/surefire-reports.html`
- **Format**: HTML
- **Content**: Test execution time, pass/fail status, error details

![TDD Surefire Reports](test-reports/surefire1.png)
![TDD Surefire Reports](test-reports/surefire1.png)

### BDD Reports
- **HTML Report**: `target/cucumber-reports/index.html`
- **JSON Report**: `target/cucumber.json`
- **Features Covered**:
  - Scenario: Search for existing capstone
  - Scenario: Verify capstone propagation
  - Step definitions with actual vs. expected results

![BDD Cucumber Reports](test-reports/cucumber.png)

### UI Test Reports
- **Location**: `target/surefire-reports/TEST-com.capstone.discovery.ui.SeleniumUITest.xml`
- **Format**: XML (JUnit format)
- **Content**: Browser interactions, assertions, execution logs

---

## Key Differences: TDD vs BDD vs UI Testing

| Aspect | TDD | BDD | UI Testing |
|--------|-----|-----|-----------|
| **Focus** | Code unit functionality | User behavior & acceptance | User interface & interactions |
| **Written By** | Developers | Developers & QA/Business Analysts | QA Engineers |
| **Language** | Java/Code | Plain English (Gherkin) | Java/Selenium |
| **Scope** | Small (individual methods) | Medium (features/workflows) | Large (full system) |
| **Speed** | Fast (milliseconds) | Medium (seconds) | Slow (minutes) |
| **Tools** | JUnit | Cucumber | Selenium |
| **Maintenance** | Low | Low | High |
| **Readability** | Technical | Non-technical friendly | Technical |
| **Location** | `service/` | `bdd/` + `features/` | `ui/` |

---

## Dependencies

Key Maven dependencies used:
- **spark-core**: Lightweight Web framework
- **junit-jupiter**: Unit testing
- **cucumber-java**: BDD framework
- **selenium-java**: UI automation
- **testng**: Testing framework

See `pom.xml` for complete dependency list.

---

## Notes

- Tests require Java 17+
- The web application starts automatically during BDD and UI tests
- WebDriver Manager automatically downloads the correct Chrome driver
- All tests run headless (no browser window) by default for CI/CD compatibility

---

## Workshop Outcomes

By completing this workshop, you will understand:
1. ✅ How to write unit tests using TDD approach
2. ✅ How to write behavior-driven tests using Gherkin syntax
3. ✅ How to automate UI testing with Selenium
4. ✅ How to integrate multiple testing frameworks in Maven
5. ✅ How to generate and interpret test reports
6. ✅ Best practices for test organization and maintainability


---

## Nest Step:

Integrate TDD, BDD, and UI testing execution within a CI/CD pipeline using Github Actions.