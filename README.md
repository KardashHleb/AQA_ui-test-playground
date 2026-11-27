# AQA UI Test Playground

UI test automation framework for [UI Testing Playground](http://www.uitestingplayground.com) -
a site built to reproduce the typical pain points of UI automation: dynamic IDs, delays,
overlapping elements, hidden layers, shadow DOM, frames, alerts and so on.

Every scenario of the playground is covered by at least one test (29 pages, 37 tests).

Known gaps and planned improvements are described in [OPEN_ISSUES.md](OPEN_ISSUES.md).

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

## Architecture

The framework is built on the **Page Object Model** with a **Fluent Interface**, plus a thin
support layer that owns the browser lifecycle and failure reporting.

### Patterns used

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

### Framework diagram

```mermaid
flowchart TB
    subgraph Run["Run"]
        G["Gradle wrapper<br/>gradlew test allureReport"]
        JP["JUnit Platform<br/>(Jupiter engine)"]
    end

    subgraph Tests["Test layer: tests/"]
        T["*Test classes<br/>Arrange - Act - Assert<br/>JUnit assertions"]
    end

    subgraph Support["Support layer: support/"]
        B["BaseUiTest<br/>@BeforeEach: start ChromeDriver<br/>@AfterEach: quit<br/>BASE_URL"]
        W["AllureTestWatcher<br/>(JUnit TestWatcher)"]
        A["AllureAttachments<br/>screenshot, URL/title, stack trace"]
        E["Elements<br/>JS helpers"]
    end

    subgraph Pages["Page layer: pages/"]
        P["*Page classes<br/>PATH + By locators<br/>@Step actions, fluent API<br/>WebDriverWait + ExpectedConditions"]
    end

    subgraph Browser["Browser"]
        SM["Selenium Manager<br/>(resolves chromedriver)"]
        CD["ChromeDriver"]
        C["Google Chrome"]
        SUT[("uitestingplayground.com")]
    end

    subgraph Output["Output: build/"]
        AR["allure-results/"]
        RP["reports/allure-report/"]
        LG["logs/test.log"]
    end

    G --> JP --> T
    T -- "extends" --> B
    B -. "@ExtendWith" .-> W
    W --> A
    T -- "uses" --> P
    P --> E
    P -- "WebDriver API" --> CD
    B -- "creates" --> CD
    SM --> CD --> C --> SUT

    P -- "@Step (AspectJ)" --> AR
    A --> AR
    AR -- "allureReport" --> RP
    B -. "SLF4J / Logback" .-> LG
    W -. "SLF4J / Logback" .-> LG
```

### Test flow

```mermaid
sequenceDiagram
    participant J as JUnit
    participant B as BaseUiTest
    participant T as Test
    participant P as Page object
    participant D as ChromeDriver
    participant W as AllureTestWatcher

    J->>B: @BeforeEach setUpDriver()
    B->>D: new ChromeDriver(options), maximize
    J->>T: run @Test
    T->>P: new XxxPage(driver).open(BASE_URL)
    P->>D: driver.get(BASE_URL + PATH)
    T->>P: action(...)  [Allure @Step]
    P->>D: wait.until(condition) + click / sendKeys
    T->>P: getXxx()
    P-->>T: value
    T->>T: assertEquals / assertTrue
    J->>W: testSuccessful / testFailed
    W->>W: on failure: screenshot, URL, title, stack trace -> Allure
    J->>B: @AfterEach tearDownDriver()
    B->>D: quit()
```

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

### Writing a new test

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

## Coverage

| Playground page | Test class | What is checked |
|---|---|---|
| Dynamic ID | `DynamicIdTest` | Button is clicked without relying on its generated id |
| Class Attribute | `ClassAttrTest` | Primary button is found by one of its classes |
| Hidden Layers | `HiddenLayersTest` | Green button cannot be clicked twice once it is covered |
| Load Delay | `LoadDelayTest` | Waiting for a slow page load, then clicking the button |
| AJAX Data | `AjaxDataTest` | Waiting for an AJAX-loaded label and clicking it |
| Client Side Delay | `ClientDelayTest` | Waiting for a client-side generated label and clicking it |
| Click | `ClickTest` | Button turns green after a physical click |
| Text Input | `TextInputTest` | Button name changes after text input |
| Scrollbars | `ScrollbarsTest` | Button inside a scrollable container is scrolled into view and clicked |
| Dynamic Table | `DynamicTableTest` | Chrome CPU value matches the yellow label (shuffled rows/columns) |
| Verify Text | `VerifyTextTest` | Element is found by normalized text |
| Progress Bar | `ProgressBarTest` | Progress bar is stopped at 75% |
| Visibility | `VisibilityTest` | Buttons hidden in different ways are detected as not visible |
| Sample App | `SampleAppTest` | Successful login |
| Mouse Over | `MouseOverTest` | Click counter grows by two after hover re-renders the link |
| Non-Breaking Space | `NbspTest` | Button is found only with a non-breaking space in the locator |
| Overlapped Element | `OverlappedTest` | Text is entered into a partially covered field |
| Shadow DOM | `ShadowDomTest` | GUID is generated inside a shadow root |
| Alerts | `AlertsTest` | Alert, confirm and prompt dialogs |
| File Upload | `UploadTest` | File is attached with the browse input |
| Animated Button | `AnimationTest` | Moving target is clicked after the animation ends |
| Disabled Input | `DisabledInputTest` | Text is entered after the field becomes enabled |
| Auto Wait | `AutoWaitTest` | Disabled button and read-only input are used once actionable again |
| Frames | `FramesTest` | Buttons in the outer and inner frames |
| Clear Input | `ClearInputTest` | All prefilled fields are cleared |
| CSS Selectors | `CssSelectorsTest` | Different selector types, visibility, nested shadow DOM |
| Scroll To Click | `ScrollToClickTest` | All four buttons are scrolled to and clicked |
| Select | `SelectTest` | Single/multi select by text, value, regex; option with `&nbsp;` |
| Geolocation | `GeolocationTest` | "unavailable" branch (see note below) |

Note on Geolocation: the playground is served over plain http, and browsers allow the
Geolocation API only on secure origins, so the test checks the "unavailable" result.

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
