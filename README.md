# Selenium Java — Production-grade Framework

**Stack**: Selenium 4, Java 11+, TestNG, ExtentReports (Spark), WebDriverManager, Log4j2.

## Run
```bash
mvn clean test -Dbrowser=chrome -Denv=qa -Dheadless=false
```
Reports: `target/extent-report/index.html`

## Features
- Thread-safe `WebDriver` via `ThreadLocal`
- Page Object Model
- TestNG listener with ExtentReports + screenshots on failure
- Retry analyzer
- Config via `config.properties` and system properties
- Parallel execution via `testng.xml`
