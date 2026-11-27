# Running tests, report and logs

[Back to README](../README.md) | [All diagrams](diagrams.md)

## Requirements

- JDK 21
- Google Chrome
- Internet access to `uitestingplayground.com`

You don't need to install `chromedriver`: Selenium Manager downloads it automatically.

## Running tests

Windows:

```powershell
.\gradlew.bat clean test allureReport --rerun-tasks --continue
```

macOS/Linux:

```bash
./gradlew clean test allureReport --rerun-tasks --continue
```

What this does:
- always reruns the tests (`--rerun-tasks`);
- keeps the build going even if some tests fail (`--continue`);
- builds the Allure HTML report.

Run a single class or method:

```bash
./gradlew test --tests "com.example.aqa.tests.AlertsTest"
./gradlew test --tests "com.example.aqa.tests.AlertsTest.promptIsAnsweredWithNonDefaultValue"
```

## Report

- Raw data: `build/allure-results/`
- HTML: `build/reports/allure-report/allureReport/`

Don't open `index.html` via `file://` (double-click). Open the report through a server:

```powershell
.\gradlew.bat allureServe
```

```bash
./gradlew allureServe
```

The report contains every `@Step` from the page objects. When a test fails, the following is
attached:
- a screenshot;
- the page URL and title;
- the error message and stack trace.

## Logs

- Console and `build/logs/test.log` (Logback, appended between runs).
- `BaseUiTest` logs driver start/stop, `AllureTestWatcher` logs the result of each test.
