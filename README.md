# OrangeHRM Selenium Automation Framework

A clean, professional Selenium + TestNG + Maven automation framework for [OrangeHRM](https://opensource-demo.orangehrmlive.com).

---

## Tech Stack

| Tool             | Version  |
|------------------|----------|
| Java             | 21       |
| Maven            | 4.0.0    |
| Selenium         | 4.21.0   |
| TestNG           | 7.10.2   |
| WebDriverManager | 5.8.0    |
| ExtentReports    | 5.1.1    |

---

## Project Structure

```
orangehrm-automation/
├── src/test/java/com/orangehrm/
│   ├── config/
│   │   └── ConfigReader.java        # Reads config.properties
│   ├── pages/
│   │   ├── BasePage.java            # Shared page actions
│   │   ├── LoginPage.java           # Login page POM
│   │   └── DashboardPage.java       # Dashboard page POM
│   ├── tests/
│   │   ├── BaseTest.java            # Driver setup/teardown
│   │   └── LoginTest.java           # Login test cases
│   └── utils/
│       ├── DriverManager.java       # Thread-safe WebDriver manager
│       ├── WaitUtils.java           # Explicit wait helpers
│       ├── ScreenshotUtils.java     # Screenshot on failure
│       └── ExtentReportManager.java # HTML test reports
└── src/test/resources/
    ├── config.properties            # App URL, browser, credentials
    ├── testng.xml                   # TestNG suite config
    └── logback.xml                  # Logging config
```

---

## How to Run

### Prerequisites
- Java 21 installed
- Maven 4.x installed
- Google Chrome installed

### Run all tests
```bash
mvn clean test
```

### Run a specific test class
```bash
mvn clean test -Dtest=LoginTest
```

### Run with a different browser
Edit `src/test/resources/config.properties`:
```properties
browser=firefox   # or: chrome, edge
```

---

## Reports & Logs

| Output         | Location                          |
|----------------|-----------------------------------|
| HTML Report    | `reports/ExtentReport.html`       |
| Screenshots    | `reports/screenshots/`            |
| Log File       | `logs/automation.log`             |

---

## Design Principles

- **Page Object Model (POM)** — each page has its own class
- **Thread-safe** — `ThreadLocal` WebDriver supports parallel runs
- **No hardcoded values** — all config in `config.properties`
- **Auto screenshots** — captured automatically on test failure
- **Clean logging** — SLF4J + Logback for structured logs
