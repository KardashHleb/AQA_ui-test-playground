# AQA UI Test Playground

UI tests for http://www.uitestingplayground.com written with Java + Selenium + JUnit + Allure.

## Requirements

- JDK 21
- Google Chrome
- Internet access to `uitestingplayground.com`

You don't need to install `chromedriver`: Selenium Manager downloads it automatically.

## Quick start (Windows)

```bash
.\gradlew.bat clean test allureReport --rerun-tasks --continue
```
## Quick start (macOS/Linux)

```bash
./gradlew clean test allureReport --rerun-tasks --continue
```

What this does:
- always reruns the tests (`--rerun-tasks`);
- keeps the build going even if some tests fail (`--continue`);
- builds the Allure HTML report.

## Where to find the report

- Raw data: `build/allure-results/`
- HTML: `build/reports/allure-report/allureReport/`

Important: don't open `index.html` via `file://` (double-click). Open the report through a server:

## Report (Windows)

```bash
.\gradlew.bat allureServe
```

## Report (macOS/Linux)

```bash
./gradlew allureServe
```

## Logs and failures

- Run log: `build/logs/test.log`
- When a test fails, the following is attached to Allure:
  - a screenshot;
  - the page URL and title;
  - the error message and stack trace.
