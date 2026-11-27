# Diagrams

[Back to README](../README.md) | [All diagrams](diagrams.md)

Both diagrams are Mermaid and are rendered by GitHub directly.

- [Framework diagram](#framework-diagram)
- [Test flow](#test-flow)

## Framework diagram

Layers of the framework and how a test run reaches the browser and the report.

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

Description of the layers and patterns: [architecture.md](architecture.md).

## Test flow

What happens during one test, from driver start to the Allure attachments on failure.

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
