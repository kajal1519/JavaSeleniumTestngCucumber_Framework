# ParaBank Java Selenium BDD POM Framework

This project automates ParaBank registration, login, account balance extraction, negative login validation, registration validation, and test data cleanup.

Application URL:

```text
https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC
```

## Tools Used

- Java
- Selenium WebDriver
- TestNG
- Cucumber BDD
- Maven
- Page Object Model
- WebDriverManager

## Project Structure

```text
ParaBank_JavaSelenium/
|
├── src/test/java/com/parabank/
│   ├── base/
│   │   └── DriverFactory.java
│   ├── hooks/
│   │   └── Hooks.java
│   ├── pages/
│   │   ├── BasePage.java
│   │   ├── HomePage.java
│   │   ├── RegisterPage.java
│   │   ├── LoginPage.java
│   │   ├── AccountsOverviewPage.java
│   │   └── AdminPage.java
│   ├── runners/
│   │   └── TestRunner.java
│   ├── stepdefinitions/
│   │   └── ParaBankSteps.java
│   └── utils/
│       ├── ConfigReader.java
│       ├── ScreenshotUtil.java
│       └── TestData.java
|
├── src/test/resources/
│   ├── config/
│   │   └── config.properties
│   └── features/
│       └── parabank.feature
|
├── screenshots/
├── reports/
├── pom.xml
├── testng.xml
├── README.md
└── .gitignore
```

## Covered Scenarios

Positive scenario:

```text
1. Launch ParaBank.
2. Open registration page.
3. Register using fixed valid details.
4. Verify account creation.
5. Logout.
6. Login with registered credentials.
7. Verify Accounts Overview.
8. Fetch and print first available account amount.
9. Capture screenshot.
10. Clean ParaBank demo database after the scenario passes.
```

Negative scenarios:

```text
1. Invalid login should show login failure message.
2. Empty registration form should show mandatory field validation messages.
```

## Test Data

Positive user:

```text
username: kajalsharma15
password: Kajal@123
```

Invalid login user:

```text
username: invalid_user_12345
password: Invalid@123
```

## Test Data Cleanup

After the positive scenario passes, the framework opens the ParaBank Admin page and clicks the cleanup control.

```text
https://parabank.parasoft.com/parabank/admin.htm
```

ParaBank provides database-level cleanup, not single-customer deletion. This cleanup resets demo data so the same username can be registered again on the next run.

Console message:

```text
ParaBank database cleaned after positive scenario.
```

## Import into Eclipse

1. Open Eclipse.
2. Go to `File > Import`.
3. Select `Maven > Existing Maven Projects`.
4. Browse to:

```text
C:\Users\kajal\OneDrive\Documents\ParaBank_JavaSelenium
```

5. Select the project and click `Finish`.
6. Wait for Maven dependencies to download.

## Run from Command Line

```bash
cd C:\Users\kajal\OneDrive\Documents\ParaBank_JavaSelenium
mvn clean test
```

Run in headless mode:

```bash
mvn clean test -Dheadless=true
```

Run with another browser:

```bash
mvn clean test -Dbrowser=edge
mvn clean test -Dbrowser=firefox
```

## Run from Eclipse

Option 1:

```text
Right-click testng.xml > Run As > TestNG Suite
```

Option 2:

```text
Right-click TestRunner.java > Run As > TestNG Test
```

## Reports

Cucumber reports are generated in:

```text
reports/cucumber-report.html
reports/cucumber-report.json
```

TestNG reports are generated in:

```text
test-output/
```

## Screenshots

Screenshots are generated in:

```text
screenshots/
```

Screenshot examples:

```text
parabank-login-success-{timestamp}.png
negative-login-failure-{timestamp}.png
negative-registration-validation-{timestamp}.png
failed-{scenarioName}-{timestamp}.png
```

## Chrome Startup Troubleshooting

If Chrome fails with `DevToolsActivePort file doesn't exist` or `Chrome failed to start`, try:

```bash
mvn clean test -Dheadless=true
```

Or switch to Edge:

```bash
mvn clean test -Dbrowser=edge
```

The framework stores downloaded browser drivers inside:

```text
target/webdriver-cache/
```

This avoids writing WebDriver binaries into the user home cache.
