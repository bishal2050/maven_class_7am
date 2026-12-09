# Selenium Classes

A Maven-based Java Selenium automation project for learning browser automation, synchronization, TestNG, alerts, locators, page-object patterns, and data-driven testing.

## Technology Stack

- Java 8
- Apache Maven
- Selenium Java 4.53.0
- TestNG 7.12.0
- Maven Surefire 3.5.2
- Google Chrome
- Microsoft Edge
- Eclipse IDE

## Project Structure

```text
seleniumclasses/
├── pom.xml
├── Smoke
├── Regression
├── testdata/
│   └── login.csv
├── src/
│   ├── main/java/snapdata/seleniumclasses/App.java
│   └── test/java/
│       ├── locators/
│       │   └── MainLocators.java
│       ├── pages/
│       │   └── LoginPage.java
│       ├── test/
│       │   └── TestLogin.java
│       ├── utilities/
│       │   └── CsvDataReader.java
│       └── snapdata/seleniumclasses/
│           ├── AlertHandling.java
│           ├── ExplicitlyWait_Class.java
│           ├── Exception_Handling.java
│           ├── FirstDay.java
│           ├── FirstTest.java
│           ├── ImplicitlyWait.java
│           ├── LoginTest.java
│           ├── NewTest.java
│           └── SeleniumDayTwo.java
├── target/
└── test-output/
```

## Selenium Topics Covered

- Chrome and Edge WebDriver setup
- Browser navigation and window management
- Selenium locators
- Implicit waits
- Explicit waits with `WebDriverWait` and `ExpectedConditions`
- Simple, confirm, and prompt alert handling
- Selenium exception handling
- TestNG annotations, assertions, lifecycle methods, and data providers
- CSV-based data-driven testing
- Smoke and regression TestNG suites
- Page Object-style classes
- Shared locator classes
- Selenium alert verification

## Applications Used

- `https://demoblaze.com/`
- `https://demo.automationtesting.in/Alerts.html`

## Prerequisites

- Java 8 or a compatible JDK
- Apache Maven
- Google Chrome and/or Microsoft Edge
- Selenium Manager support or an installed matching browser driver
- Eclipse IDE with Maven and TestNG support

## Setup

1. Open the project in Eclipse as an existing Maven project.
2. Import the project as a Maven project if it is not already configured.
3. Wait for Maven dependencies to finish downloading.
4. Ensure the required Chrome or Edge browser is installed.
5. Keep `testdata/login.csv` in the project root relative to the Maven working directory.

## CSV Data-Driven Testing

The `test.TestLogin` class receives login scenarios through a TestNG `@DataProvider` named `loginData`.

### CSV File

`testdata/login.csv`

```csv
username,password,expectedResult,expectedMessage
testmorning,test123,success,Welcome testmorning
testmorning,test,wrong_password,Wrong password.
```

The CSV columns are:

| Column | Description |
|---|---|
| `username` | Username entered in the login modal |
| `password` | Password entered in the login modal |
| `expectedResult` | `success` or `wrong_password` |
| `expectedMessage` | Expected welcome text or alert text |

### CSV Utility Package

The `utilities` package contains `CsvDataReader`, which:

- Reads UTF-8 CSV files
- Skips empty rows
- Supports quoted values
- Validates that each row has four columns
- Returns the CSV rows as a TestNG `Object[][]` data source

### Login Test Package

The `test` package contains `TestLogin`, which:

- Starts a separate Edge browser for each test-data row
- Uses `@BeforeMethod` and `@AfterMethod` for browser setup and cleanup
- Calls `LoginPage.login(...)`
- Verifies welcome text for successful login scenarios
- Verifies and accepts the alert for unsuccessful login scenarios
- Uses `WebDriverWait` instead of fixed `Thread.sleep` calls for alert and welcome-message synchronization

## Running the Project

### Run the Maven Smoke Suite

```powershell
mvn test
```

The active Surefire suite is the `Smoke` suite. Maven loads the dependencies and TestNG configuration from `pom.xml`.

### Run the CSV Login Test

```powershell
mvn test -Dtest=test.TestLogin
```

The TestNG data provider runs the `loginTest` method once for each CSV row.

### Run a TestNG XML Suite Directly

```powershell
mvn test -Dsurefire.suiteXmlFiles=Smoke
mvn test -Dsurefire.suiteXmlFiles=Regression
```

### Run from Eclipse

- Right-click `TestLogin.java` and select **Run As → TestNG Test**.
- Right-click `Smoke` or `Regression` and run it as a TestNG suite.
- Right-click a standalone class containing a `main` method and select **Run As → Java Application**.

## Test Suites

### Smoke

- Suite name: `Suite`
- Parallel execution: enabled
- Thread count: 2
- Test class: `snapdata.seleniumclasses.LoginTest`

### Regression

- Suite name: `Suite`
- Parallel execution: disabled
- Test class: `snapdata.seleniumclasses.LoginTest`

The `Regression` suite is currently commented out in `pom.xml`. The CSV-driven `test.TestLogin` class is run separately unless added to a suite XML file.

## Test Reports

- Maven Surefire reports: `target/surefire-reports/`
- Compiled application classes: `target/classes/`
- Compiled test classes: `target/test-classes/`
- Eclipse/TestNG HTML reports: `test-output/`
- XML test results: `test-output/testng-results.xml`

## Maven Configuration

| Setting | Value |
|---|---|
| Group ID | `snapdata` |
| Artifact ID | `seleniumclasses` |
| Version | `0.0.1-SNAPSHOT` |
| Packaging | `jar` |
| Selenium | `4.53.0` |
| TestNG | `7.12.0` |
| Surefire | `3.5.2` |
| Source encoding | `UTF-8` |

## Notes

- Selenium Manager may provide browser drivers automatically with supported Selenium versions.
- Chrome and Edge browser sessions require compatible, available browser installations.
- The project contains standalone Java examples and TestNG test classes.
- Browser cleanup uses `driver.quit()` for complete session and process cleanup.