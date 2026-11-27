# Open issues

Known gaps of the framework and possible approaches to close them.
None of these are in progress - the list documents the current limitations and the intended
direction, so that the next contributor does not have to rediscover them.

Back to [README](README.md).

| # | Title | Area | Priority |
|---|---|---|---|
| 1 | [Configuration is hardcoded](#1-configuration-is-hardcoded) | Config | High |
| 2 | [No driver factory: Chrome only, no headless](#2-no-driver-factory-chrome-only-no-headless) | Driver | High |
| 3 | [No BasePage: duplicated boilerplate and scattered timeouts](#3-no-basepage-duplicated-boilerplate-and-scattered-timeouts) | Pages | High |
| 4 | [No CI pipeline](#4-no-ci-pipeline) | CI/CD | High |
| 5 | [Tests cannot run in parallel](#5-tests-cannot-run-in-parallel) | Driver | Medium |
| 6 | [Allure report has no structure or metadata](#6-allure-report-has-no-structure-or-metadata) | Reporting | Medium |
| 7 | [No tags or test suites](#7-no-tags-or-test-suites) | Runner | Medium |
| 8 | [Failure diagnostics are incomplete](#8-failure-diagnostics-are-incomplete) | Reporting | Medium |
| 9 | [No remote execution (Selenium Grid / Docker)](#9-no-remote-execution-selenium-grid--docker) | Infrastructure | Medium |
| 10 | [Only happy paths; test data is hardcoded](#10-only-happy-paths-test-data-is-hardcoded) | Tests | Medium |
| 11 | [Assertions stop at the first failure](#11-assertions-stop-at-the-first-failure) | Tests | Low |
| 12 | [No policy for flaky tests](#12-no-policy-for-flaky-tests) | Runner | Low |
| 13 | [No action logging on the driver level](#13-no-action-logging-on-the-driver-level) | Logging | Low |
| 14 | [Log file grows between runs](#14-log-file-grows-between-runs) | Logging | Low |
| 15 | [Repository hygiene and dependency updates](#15-repository-hygiene-and-dependency-updates) | Tooling | Low |

---

## 1. Configuration is hardcoded

**Area:** Config | **Priority:** High

**Current state.** `BASE_URL` is a constant in `BaseUiTest`. The browser, window size and
timeouts are fixed in code. Running against another environment or with other settings
requires editing source files.

**Proposed approach.**
- Add `src/test/resources/config.properties` with defaults: `baseUrl`, `browser`, `headless`,
  `timeout.default`, `timeout.long`.
- Add a `Config` class that reads the file and lets system properties / environment variables
  override any key (`-DbaseUrl=...`, `BROWSER=firefox`). The
  [Owner](https://github.com/matteobaccan/owner) library does this out of the box; a plain
  `Properties` wrapper is enough as well.
- Forward `-D` properties from Gradle to the test JVM in `build.gradle`
  (`systemProperties System.getProperties().findAll { ... }`).

**Done when.** No URL, browser name or timeout literal is left in `pages/`, `tests/` or
`support/`; every value can be overridden from the command line.

---

## 2. No driver factory: Chrome only, no headless

**Area:** Driver | **Priority:** High

**Current state.** `BaseUiTest.setUpDriver()` creates `ChromeDriver` directly. There is no way
to run Firefox or Edge and no headless mode, which is required on CI agents without a display.

**Proposed approach.**
- Introduce `DriverFactory` (Factory pattern) with `create(BrowserType)` returning a configured
  `WebDriver` for Chrome, Firefox and Edge. Browser-specific options (the current
  `--disable-features=HttpsUpgrades,...` flag for Chrome) move there.
- `headless=true` from config adds `--headless=new` and a fixed window size instead of
  `maximize()`.
- `BaseUiTest` asks the factory for a driver instead of calling `new ChromeDriver(...)`.

**Done when.** `./gradlew test -Dbrowser=firefox -Dheadless=true` runs the suite in headless
Firefox without code changes.

---

## 3. No BasePage: duplicated boilerplate and scattered timeouts

**Area:** Pages | **Priority:** High

**Current state.** All 29 page objects repeat the same fields and constructor (`driver`,
`WebDriverWait`), the same `open(String baseUrl)` method and the same
`wait.until(ExpectedConditions...)` calls. Timeouts are chosen per page: 10, 15, 20, 25, 30 and
60 seconds.

**Proposed approach.**
- Add an abstract `BasePage<T extends BasePage<T>>` that owns `driver` and `wait`, defines an
  abstract `path()` and a generic `open()` returning `T`, so fluent chaining keeps working.
- Add protected helpers: `click(By)`, `type(By, String)`, `textOf(By)`, `waitVisible(By)`,
  `waitClickable(By)`.
- Take timeouts from `Config` (see #1): a default timeout for most pages and a named long
  timeout for the slow scenarios (Load Delay, AJAX Data, Progress Bar).
- Base URL comes from config, so `open(BASE_URL)` becomes `open()`.

**Done when.** Page objects contain only locators and page-specific actions; there is one
place to change the default timeout.

---

## 4. No CI pipeline

**Area:** CI/CD | **Priority:** High

**Current state.** Tests are only run locally. There is no automatic run on push or pull
request and no published report.

**Proposed approach.**
- GitHub Actions workflow `.github/workflows/ui-tests.yml`: triggers on `push`,
  `pull_request`, `workflow_dispatch` (with `browser` input) and a nightly `schedule`.
- Steps: `actions/setup-java` (Temurin 21, Gradle cache), `browser-actions/setup-chrome`,
  `./gradlew test -Dheadless=true --continue`, then `allureReport`.
- Upload `build/allure-results` and `build/logs` as artifacts on every run.
- Publish the HTML report to GitHub Pages and keep Allure history between runs (copy
  `history/` from the previous report into the new results before generating).

**Done when.** Every pull request shows a test status check, and the latest report with trend
graphs is available on GitHub Pages.

Depends on: #1, #2.

---

## 5. Tests cannot run in parallel

**Area:** Driver | **Priority:** Medium

**Current state.** The driver is an instance field of `BaseUiTest` and the suite runs
sequentially. A full run opens 37 browser sessions one after another, and almost all of the
time is spent waiting on the site.

**Proposed approach.**
- Keep one driver per test, but hold it in a `DriverManager` with `ThreadLocal<WebDriver>` so
  that page objects and `AllureTestWatcher` get the driver of their own thread.
- Enable JUnit parallel execution in `junit-platform.properties`:
  `junit.jupiter.execution.parallel.enabled=true`, mode `concurrent` for classes, a fixed
  pool size taken from config.
- Mark tests that must not run concurrently with `@Isolated` or `@ResourceLock` if any appear.

**Done when.** The suite runs with N threads, the total time drops roughly by N, and screenshots
in the report belong to the right test.

Depends on: #2.

---

## 6. Allure report has no structure or metadata

**Area:** Reporting | **Priority:** Medium

**Current state.** Tests have no `@DisplayName`, `@Epic`, `@Feature`, `@Story`, `@Severity`
or links. The report shows only class and method names in a flat list, and there is no
environment block.

**Proposed approach.**
- Annotate tests: `@Epic("UI Testing Playground")`, `@Feature` per playground page,
  `@DisplayName` with a readable sentence, `@Severity`, `@Link` to the playground page.
- Generate `environment.properties` into `allure-results` before the run (browser, browser
  version, base URL, OS, Java version).
- Add `categories.json` to separate product failures (assertion errors) from test
  infrastructure failures (`TimeoutException`, `NoSuchElementException`,
  `SessionNotCreatedException`).

**Done when.** The Behaviors tab groups tests by playground page, and the Overview tab shows
the environment and failure categories.

---

## 7. No tags or test suites

**Area:** Runner | **Priority:** Medium

**Current state.** The only options are "run everything" or `--tests` with a class name. There
is no quick smoke set for a pull request check.

**Proposed approach.**
- Add `@Tag("smoke")` / `@Tag("regression")` (or meta-annotations `@Smoke`, `@Regression`).
- Add Gradle tasks `smokeTest` and `regressionTest` of type `Test` that use
  `useJUnitPlatform { includeTags ... }`, or a single `-Ptags=smoke` property.

**Done when.** `./gradlew smokeTest` runs a short subset in a few minutes and can be used as a
pull request check in CI (#4).

---

## 8. Failure diagnostics are incomplete

**Area:** Reporting | **Priority:** Medium

**Current state.** On failure `AllureTestWatcher` attaches a screenshot, URL/title and the stack
trace. That is often not enough for timing issues or JS errors on the page.

**Proposed approach.**
- Attach page source (`driver.getPageSource()`) as `text/html`.
- Attach the browser console log (`driver.manage().logs().get(LogType.BROWSER)` for Chrome, or
  BiDi `LogInspector` in Selenium 4).
- Optionally record a video of the session when running in a container (#9) and attach it to
  failed tests only.

**Done when.** A failed test in the report has screenshot, DOM, console log and stack trace.

---

## 9. No remote execution (Selenium Grid / Docker)

**Area:** Infrastructure | **Priority:** Medium

**Current state.** Tests need a locally installed Chrome. Results depend on the local browser
version.

**Proposed approach.**
- Support `RemoteWebDriver` in `DriverFactory` (#2) when `remoteUrl` is set in config.
- Add `docker-compose.yml` with Selenium Grid 4 (hub + Chrome and Firefox nodes, optionally the
  video recorder image).
- Optionally run the tests themselves in a container (`gradle:jdk21` image) so that the whole
  stack starts with one command.

**Done when.** `docker compose up -d` followed by `./gradlew test -DremoteUrl=http://localhost:4444`
runs the suite in a pinned browser version.

Depends on: #1, #2.

---

## 10. Only happy paths; test data is hardcoded

**Area:** Tests | **Priority:** Medium

**Current state.** Most scenarios have one positive test. For example, `SampleAppTest` checks a
successful login only; the wrong password, empty user name and logout flows are not covered.
Values such as the user name and password are literals inside tests.

**Proposed approach.**
- Use `@ParameterizedTest` with `@CsvSource` / `@MethodSource` for data-driven cases (login with
  different inputs, select options, text input values).
- Add negative cases where the playground has them (Sample App: invalid password, empty name,
  log out).
- Move shared data to test data classes or resource files instead of literals in test bodies.

Note: the Geolocation page cannot reach its "success" branch because the playground is served
over plain http and the browser blocks the Geolocation API on insecure origins. This stays a
known limitation of the site, not a missing test.

**Done when.** Every page with a negative scenario has at least one negative test, and repeated
inputs come from a data source rather than copy-pasted tests.

---

## 11. Assertions stop at the first failure

**Area:** Tests | **Priority:** Low

**Current state.** Tests use plain JUnit assertions. `VisibilityTest` and `CssSelectorsTest`
already group checks with `assertAll`, but other multi-check tests do not: for example
`ClearInputTest` asserts inside a loop over 9 fields and `SelectTest` makes several sequential
checks, so only the first mismatch is reported.

**Proposed approach.**
- Apply one rule everywhere: independent checks are grouped with `assertAll`, or with AssertJ
  `SoftAssertions` if AssertJ is added.
- With AssertJ, use fluent assertions with descriptions (`as("...")`) for readable failure
  messages in the report.

**Done when.** A multi-element test reports every mismatched element in one run.

---

## 12. No policy for flaky tests

**Area:** Runner | **Priority:** Low

**Current state.** The playground deliberately produces timing issues (delays, animations,
random progress speed). A single slow response fails the build, and there is no way to tell a
flaky test from a real regression.

**Proposed approach.**
- Add the Gradle `org.gradle.test-retry` plugin with `maxRetries = 1` on CI only and
  `failOnPassedAfterRetry = false`.
- Mark retried tests as flaky in Allure so they stay visible instead of being silently hidden.
- Treat retries as a signal to fix the wait in the page object, not as a fix.

**Done when.** CI is not red because of a single network hiccup, and flaky tests are listed in
the report.

---

## 13. No action logging on the driver level

**Area:** Logging | **Priority:** Low

**Current state.** Only page object methods annotated with `@Step` are visible in the report;
the log file contains only driver start/stop and test results. Low-level actions (which
element was clicked, what was typed) are not logged.

**Proposed approach.**
- Wrap the driver with Selenium's `EventFiringDecorator` and a `WebDriverListener` that logs
  `beforeClick`, `beforeSendKeys`, `beforeGet`, `onError` through SLF4J.
- Mask typed values for fields that look like passwords.

**Done when.** `build/logs/test.log` shows the sequence of driver actions for every test.

---

## 14. Log file grows between runs

**Area:** Logging | **Priority:** Low

**Current state.** `logback-test.xml` writes to `build/logs/test.log` with `append=true`.
Runs without `clean` keep appending, and with parallel execution (#5) lines from different
tests will interleave.

**Proposed approach.**
- Switch to a file per run (timestamp in the file name) or `append=false`.
- Put the test name into MDC in `AllureTestWatcher` / a `BeforeEachCallback` and add `%X{test}`
  to the pattern; optionally use `SiftingAppender` for a log file per test and attach it to
  Allure.

**Done when.** Each run, and ideally each test, has its own readable log.

---

## 15. Repository hygiene and dependency updates

**Area:** Tooling | **Priority:** Low

**Current state.**
- IDE files from `.idea/` are committed.
- Dependency versions are spread over `build.gradle` (Selenium 4.21.0 and JUnit 5.10.2 are
  behind the current releases).
- There is no code style check or formatter.

**Proposed approach.**
- Remove `.idea/` from the repository and add it to `.gitignore`.
- Move versions to a Gradle version catalog (`gradle/libs.versions.toml`).
- Enable Dependabot (or Renovate) for Gradle and GitHub Actions.
- Add Spotless or Checkstyle and `.editorconfig`; run the check in CI (#4).

**Done when.** The repository contains only project files, versions live in one place and
update automatically through pull requests, and style is checked on every build.
