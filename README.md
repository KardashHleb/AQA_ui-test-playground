# AQA UI Test Playground

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.21-43B02A?logo=selenium&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5.10-25A162?logo=junit5&logoColor=white)
![Allure](https://img.shields.io/badge/Allure_Report-2.35-FF6A00)
![Gradle](https://img.shields.io/badge/Gradle-8.7-02303A?logo=gradle&logoColor=white)
![Chrome](https://img.shields.io/badge/Google_Chrome-latest-4285F4?logo=googlechrome&logoColor=white)
![Logback](https://img.shields.io/badge/SLF4J_+_Logback-logging-6D4C41)
![Page Object](https://img.shields.io/badge/pattern-Page_Object-8A2BE2)
![Coverage](https://img.shields.io/badge/playground_pages-29%2F29-brightgreen)

UI test automation framework for [UI Testing Playground](http://www.uitestingplayground.com) -
a site built to reproduce the typical pain points of UI automation: dynamic IDs, delays,
overlapping elements, hidden layers, shadow DOM, frames, alerts and so on.

Every scenario of the playground is covered by at least one test (29 pages, 37 tests).

Known gaps and planned improvements are described in [OPEN_ISSUES.md](OPEN_ISSUES.md).

## Quick start

Requirements: JDK 21, Google Chrome, internet access to `uitestingplayground.com`. No
`chromedriver` installation needed: Selenium Manager downloads it.

```bash
# Windows
.\gradlew.bat clean test allureReport --rerun-tasks --continue

# macOS/Linux
./gradlew clean test allureReport --rerun-tasks --continue

# Open the Allure report through a local server
./gradlew allureServe
```

## Documentation

| Document | Contents |
|----------|----------|
| [Diagrams](docs/diagrams.md) | Framework diagram and test flow |
| [Architecture](docs/architecture.md) | Tech stack, patterns, project structure, how to write a new test |
| [Coverage](docs/coverage.md) | Which test covers which playground page and what it checks |
| [Running tests, report and logs](docs/running.md) | Run options, Allure report, logs and failure attachments |
| [Open issues](OPEN_ISSUES.md) | Known gaps and proposed approaches |
