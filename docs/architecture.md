# Architecture

[Back to README](../README.md) | [All diagrams](diagrams.md)

The framework is built on the **Page Object Model** with a **Fluent Interface**, plus a thin
support layer that owns the browser lifecycle and failure reporting.

Framework diagram and test flow: [diagrams.md](diagrams.md).

## Tech stack

| Area | Tool | Version | Purpose |
|---|---|---|---|
| Language | Java | 21 (Gradle toolchain) | Test code |
| Build | Gradle (wrapper) | 8.7 | Build, dependency management, test run |
| Browser automation | Selenium WebDriver | 4.21.0 | Driving Chrome |
| Driver management | Selenium Manager | bundled with Selenium | Downloads a matching `chromedriver` automatically |
| Test runner | JUnit 5 (Jupiter) | 5.10.2 | Test lifecycle, assertions, extensions |
| Reporting | Allure (JUnit 5 adapter + CLI) | 2.35.2 / 2.42.0 | HTML report with steps and attachments |
| Gradle plugin | `io.qameta.allure` | 2.12.0 | `allureReport` / `allureServe` tasks, AspectJ weaving for `@Step` |
| Logging | SLF4J + Logback | 2.0.13 / 1.5.33 | Console and file log |

## Patterns used

- **Page Object Model.** Each playground page has its own class in `pages/`. A page object
  holds the page path, the locators (`private static final By`) and the user actions on that
  page. Tests never touch locators or `WebDriver` directly - they talk to the page object only.
- **Fluent Interface (method chaining).** Actions return the page itself (`open()` returns
  `this`), so a test reads as a sequence of steps:
  `new SampleAppPage(driver).open(BASE_URL).login(user, password)`.
- **Template Method / Base Test.** `BaseUiTest` defines the lifecycle for every test:
  `@BeforeEach` starts Chrome, `@AfterEach` quits it. Tests only extend it and describe the
  scenario.
- **Observer (JUnit 5 extension).** `AllureTestWatcher` implements `TestWatcher` and reacts to
  test results: on failure it attaches a screenshot, URL/title and the stack trace to Allure.
  It is registered once on `BaseUiTest` via `@ExtendWith`.
- **Utility / Helper.** `Elements` groups JavaScript-based checks that plain WebDriver does not
  provide (is the element on top at its center point, is it off screen, scroll into center,
  OS-specific select-all chord).
- **Explicit waits only.** Every page object owns a `WebDriverWait` and synchronizes on
  `ExpectedConditions`. There is no `Thread.sleep` and no implicit wait in the project.
- **Arrange - Act - Assert.** Assertions live only in tests; page objects return data
  (`getLoginStatusText()`, `getCellValue(...)`) and do not assert.

## Project structure

```
src/test/
  java/com/example/aqa/
    pages/      page objects, one per playground page (29)
    support/    BaseUiTest, AllureTestWatcher, AllureAttachments, Elements
    tests/      JUnit 5 test classes, one per playground page (29)
  resources/
    allure.properties          Allure results directory
    junit-platform.properties  enables JUnit extension autodetection
    logback-test.xml           console + build/logs/test.log
build.gradle                   dependencies, Allure plugin, test task
```

## Writing a new test

1. Add a page object to `pages/`: path constant, `By` locators, a constructor that creates a
   `WebDriverWait`, an `open(String baseUrl)` method returning `this`, and actions annotated
   with `@Step`.
2. Add a test class to `tests/` that extends `BaseUiTest` and uses only the page object.
3. Keep waits inside the page object; keep assertions inside the test.

```java
class SampleAppTest extends BaseUiTest {

    @Test
    void successfulLoginWithNonEmptyUserName() {
        SampleAppPage page = new SampleAppPage(driver).open(BASE_URL);

        page.login("testuser", "pwd");

        assertEquals("Welcome, testuser!", page.getLoginStatusText());
    }
}
```
