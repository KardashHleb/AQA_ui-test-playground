# Coverage

[Back to README](../README.md) | [All diagrams](diagrams.md)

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
