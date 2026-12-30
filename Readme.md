# Toolshop Test Automation

Automated UI and API tests for [Practice Software Testing (Toolshop)](https://practicesoftwaretesting.com), a public demo e-commerce application.

- **UI tests** use Selenium WebDriver and JUnit 5.
- **API tests** use REST Assured, with JSON Schema checks on responses.
- **Both suites are data-driven.** Test cases live in two Excel workbooks. The framework reads the rows marked for automation and runs one test per row (or per group of rows). After each API run, the actual status and result are written back to a copy of the workbook.

## Tech stack

| Area | Library / tool |
|---|---|
| Language and build | Java 21, Maven (`pom.xml`, Surefire 3.6.1) |
| UI automation | Selenium (`selenium-java`), Chrome, Firefox, or Edge |
| API testing | REST Assured, `json-schema-validator`, Jackson |
| Test framework | JUnit 5 (Jupiter, Params, Platform Launcher), JUnit BOM |
| Test data | Apache POI 6.0.0 (`poi-ooxml`) |
| Reporting | Allure (`allure-junit-platform`, `allure-rest-assured`, `allure-maven` plugin) |
| Logging | Log4j2 (`log4j2.xml`) |
| Other | AspectJ weaver (Allure agent), Guava, Jakarta Validation |
| CI | GitHub Actions |

## What's covered

### UI (`Toolshop-UI-Tests.xlsx`)

The workbook's Test Scenarios sheet defines 11 scenarios (`UI-SCN-001` to `UI-SCN-011`):

| Scenarios | Area |
|---|---|
| 001 to 002 | Registration: validation and valid account creation |
| 003 to 004 | Login, logout, and access to account pages |
| 005 to 007 | Catalogue: product list, sorting, keyword search, and filters |
| 008 to 009 | Add to cart, quantity limits, cart totals, removal, and empty cart |
| 010 to 013 | Checkout: sign-in, guest checkout, billing address, and payment methods |
| 011 | Contact form |

Test Cases also refer to `UI-SCN-012` to `UI-SCN-014`, which are not defined in the Test Scenarios sheet. See [Known issues](#known-issues).

### API (`Toolshop-API-Tests.xlsx`)

The workbook defines 20 scenarios (`API-SCN-001` to `API-SCN-020`) with 222 test cases:

| Scenarios | Area | Endpoints |
|---|---|---|
| 001 to 005 | Users | `/users/register`, `/login`, `/logout`, `/refresh`, `/me`, `/change-password`, `/users/{userId}` |
| 006 to 008 | Products | `/products`, `/products/{id}`, related, specs, filters, sorting, search |
| 009 to 010 | Brands and categories | List, detail, search, create, update, delete, with role and conflict checks |
| 011 to 012 | Cart | `/carts`, add item, update quantity, remove item, delete cart |
| 013 | Payments | `/payment/check` for each payment method |
| 014 to 016 | Invoices | Authenticated and guest invoices, invoice lookup, PDF endpoints |
| 017 to 018 | Contact messages | `/messages`, admin reply and status updates |
| 019 | Favorites | Add, list, read, delete |
| 020 | Postcode lookup | `/postcode-lookup`, including length limits |

## Project structure

```
ToolShop-Test-Automation/
├── pom.xml                                   # Dependencies, Java 21, Surefire, Allure plugin
├── README.md
├── .gitignore
├── .idea/                                    # IntelliJ settings (committed by mistake, see Known issues)
├── .github/workflows/
│   ├── toolshop-api-workflow.yml             # CI: API suite
│   └── toolshop-ui-workflow.yml              # CI: UI suite
└── src/test/
    ├── java/com/toolshop/
    │   ├── api/
    │   │   ├── base/                         # Shared API setup
    │   │   │   ├── BaseApi.java              # REST Assured base spec, filters, base URL (api.local.url)
    │   │   │   ├── BaseApiTest.java          # Abstract test class; writes API results after the class runs
    │   │   │   └── TokenManager.java         # Logs in once per role, caches the token, refreshes it before expiry
    │   │   ├── services/                     # One class per API resource; builds requests and returns responses
    │   │   │   ├── Brand.java, Cart.java, Category.java, Contact.java, Favorite.java
    │   │   │   ├── Image.java, Invoice.java, Payment.java, Postcode.java, Product.java
    │   │   │   ├── ProductSpec.java, Report.java, User.java
    │   │   ├── models/
    │   │   │   ├── request/                  # Request bodies (brand, category, user, payment, invoice, contact, product, ...)
    │   │   │   └── response/                 # Response models (cart, product, invoice, contact, report, ...)
    │   │   └── tests/                        # Test classes, tagged by resource
    │   │       ├── CartServiceTests.java
    │   │       ├── ContactServicesTests.java
    │   │       ├── InvoiceServicesTests.java
    │   │       ├── PaymentServiceTests.java
    │   │       ├── ProductServicesTests.java
    │   │       └── UserServiceTests.java
    │   ├── ui/
    │   │   ├── base/
    │   │   │   ├── BaseUiTest.java           # Abstract test class: opens a fresh browser per test (ui.local.url)
    │   │   │   ├── BasePage.java             # Shared page-object behaviour
    │   │   │   └── DriverFactory.java        # Creates Chrome, Firefox, or Edge from ui.browser and ui.headless
    │   │   ├── pages/                        # Page objects, one class per page
    │   │   │   ├── AccountPage, ContactPage, FavoritesPage, ForgotPasswordPage, HomePage
    │   │   │   ├── InvoicesPage, MessagesPage, ProductPage, ProfilePage, RegistrationPage
    │   │   │   ├── SignInPage, SignedInContactPage
    │   │   │   └── Cart/                     # Checkout steps
    │   │   │       ├── CartPage, CartSignInPage, CartBillingPage, CartPaymentPage
    │   │   └── tests/                        # Test classes, tagged by feature
    │   │       ├── CartTests.java
    │   │       ├── ContactTests.java
    │   │       ├── ProductTests.java
    │   │       └── RegistrationTests.java
    │   └── utilities/
    │       ├── config/ConfigReader.java      # Reads config.properties and -D system properties
    │       ├── enums/                        # ContactStatus, ContactSubject, InvoiceStatus, PaymentMethod, Role
    │       ├── filters/LoggingFilter.java    # REST Assured filter: logs each request and response
    │       ├── helpers/                      # ActionsUtilities, CommonUtilities, ElementUtilities,
    │       │                                 # SwitchUtilities, UtilityDriver, WaitUtilities
    │       ├── logging/TestLogging.java      # JUnit extension: logs test start and end
    │       ├── screenshot/ScreenshotOnFailure.java   # Saves a screenshot to docs/screenshots on UI failure
    │       └── testdata/                     # Excel readers and result writers
    │           ├── UiExcelTestCases.java     # Reads the UI workbook; resolves placeholders
    │           ├── UiTestCaseRow.java        # One UI test case row (record)
    │           ├── ApiExcelTestCases.java    # Reads the API workbook; resolves placeholders
    │           ├── ApiTestCaseRow.java       # One API test case row (record)
    │           ├── ApiTestResultRecorder.java    # Collects the actual status and result of each API test
    │           └── ApiExcelResultWriter.java     # Writes those results to a copy of the workbook
    └── resources/
        ├── config.properties                 # All configuration keys (see Configuration)
        ├── log4j2.xml                        # Console and rolling file logging
        ├── schemas/                          # JSON Schemas for response (and request) bodies
        │   ├── brand/, cart/, category/, contact/, favorite/, invoice/
        │   ├── payment/, product/, user/
        └── testdata/
            ├── Toolshop-UI-Tests.xlsx        # UI test scenarios and cases
            ├── Toolshop-API-Tests.xlsx       # API test scenarios and cases
            └── ~$Toolshop-UI-Tests.xlsx      # Excel lock file. Should not be committed (see Known issues)
```

Folders created at runtime (not committed, ignored by `.gitignore`):

- `target/`: compiled classes, Surefire reports, Allure results and report, logs, and the result workbooks
- `docs/screenshots/`: failure screenshots from UI tests

## How a test runs

1. **Data.** A test class asks the reader for a parameter group, for example `UiExcelTestCases.forParameterGroup("QTY_POS")`. The reader loads the workbook once per JVM, keeps only rows whose **Automation** cell is `Yes`, and resolves the placeholders in the data cells.
2. **Setup.** For UI tests, `BaseUiTest` creates a browser with `DriverFactory` and opens `ui.local.url`. For API tests, `BaseApi` sets the base URI and filters. `TokenManager` logs in as the role the test needs (or reuses a cached token) and refreshes it before it expires.
3. **Action.** The test calls page objects (UI) or service classes (API). Endpoint paths and request building belong in `services/`, not in the test.
4. **Assertion.** JUnit 5 assertions check the page or the response. API tests also check the response against a JSON Schema from `resources/schemas/`.
5. **Recording.**
   - API: `ApiTestResultRecorder` stores the actual status and result for each Test Case ID. When the class ends, `ApiExcelResultWriter` copies the master workbook to `target/test-results/` and fills in the **Actual Status**, **Actual Result**, and **Status** columns. The master workbook is not changed.
   - UI: a failed test saves a screenshot to `docs/screenshots/` (`screenshots.on.failure=true`).
6. **Teardown.** `BaseUiTest` closes the browser. Every test should work on data it creates itself, so it does not depend on what an earlier test left behind.

## Test data (Excel)

Each workbook has a **Test Scenarios** sheet and a **Test Cases** sheet. The UI workbook also has a `Sheet1` (see [Known issues](#known-issues)). The reader finds columns by their header names, so column order does not matter. The sheet name is set by `excel.sheet.cases` (default `Test Cases`).

### Columns that the framework reads

| Column | Workbook | Used for |
|---|---|---|
| `Test Case ID` | Both | Identifies the row. It appears in test names and in the results file. Rows with a blank ID are skipped. |
| `Scenario ID` | Both | Links the case to a row in Test Scenarios. |
| `Test Case Title` | Both | Test display name. |
| `Test Data` | UI | Input values, in `key:value;` form. |
| `Method`, `Endpoint`, `Request Parameter`, `Request Body` | API | The HTTP request. |
| `Expected Status` | API | The expected HTTP status. A blank value is read as `0`. A value such as `N/A` stops the run with an error. |
| `Automation` | Both | Only rows with `Yes` (any case) are loaded. Other values, such as `No`, `-`, or blank, are skipped. |
| `Parameter Group` | Both | Groups rows that share one parameterized test. Use the `PREFIX_TYPE` pattern, for example `QTY_POS`, `QTY_NEG`, `LOG_NEGATIVE`, `CART_LOG`. |
| `Status` | UI and API | Current result (`Not Run`, `Pass`, `Fail`). Updated by the framework in the copied results file. |
| `Actual Status`, `Actual Result` | API | Written by the framework after a run. Leave them blank in the master workbook. |

The other columns (Preconditions, Test Steps, Expected Result, Test Technique, Type, Priority) are for people. The framework does not read them.

### Placeholders

The reader replaces these tokens when it loads a row, so each run creates unique data:

| Token | Meaning | Example |
|---|---|---|
| `{timestamp}` | Current time in milliseconds. Makes emails and names unique. | `unique+{timestamp}@example.com` |
| `{password}` | A new password that meets the password policy. | `"password": "{password}"` |
| `<pwd:N>` | A password of N characters (UI workbook). | `<pwd:7>` |
| `<len:N>` | A string of exactly N characters. | `<len:41>` |
| `<today-Ny>` | The date N years before today. Units are `y` (years), `m` (months), and `d` (days). Several parts can be combined. | `<today-18y>`, `<today+1d>` |

### Rules for the workbooks

- Set `Automation` to `Yes` only when the row has data the test can run with. Other rows stay in the workbook as manual cases.
- Keep the date columns and the `Expected Status` column as text, so Excel does not turn values like `12-12-2025` into dates.
- Use the default accounts from the Toolshop site docs for login tests. Their passwords are public and are not secrets. The configuration file lists them.
- Tests that change a user's password or profile must use a **dedicated test user**, not a default account. Never call `POST /users/forgot-password` on a default account, because it resets that account's password.
- Brand and category tests create their own records with unique names, and delete them in teardown.

## Test tags and waves

Tests carry JUnit tags, so you can run a subset without changing the code:

| Tag | Where | Meaning |
|---|---|---|
| `Positive` / `Negative` | Test methods | Happy path or invalid-input case. Matches the Type column. |
| Feature name, for example `Cart`, `Contact`, `CartServices` | Test classes | The feature or resource the class covers. |

The API plan runs in two waves: **Wave 1** covers the Positive cases, and **Wave 2** covers the Negative cases once Wave 1 passes. To run Wave 1 only:

```bash
mvn test -Dgroups=Positive
```

## Configuration

All settings are in `src/test/resources/config.properties`. A value passed on the command line overrides the file:

```bash
mvn test -Dui.headless=true -Dui.browser=firefox
```

`ConfigReader` checks a system property first (`-D`), then the file. It does **not** read environment variables, even though the header comment in `config.properties` says it does. See [Known issues](#known-issues).

| Key | Default | Purpose |
|---|---|---|
| `env.name` | `qa` | Environment label |
| `ui.local.url` | `http://localhost:4200/` | URL the UI tests open. Used by `BaseUiTest`. |
| `ui.base.url` | `https://practicesoftwaretesting.com` | Public Toolshop URL. Not used by the tests as written. |
| `ui.browser` | `chrome` | `chrome`, `firefox`, or `edge` |
| `ui.headless` | `false` | Run the browser without a window |
| `ui.window.size` | `1920x1080` | Browser window size |
| `ui.timeout.explicit.seconds` | `10` | Wait for elements |
| `ui.timeout.pageload.seconds` | `30` | Page load timeout |
| `ui.grid.url` | empty | Selenium Grid URL. Empty means a local driver. |
| `api.local.url` | `http://localhost:8091` | API base URL. Used by `BaseApi` and `TokenManager`. |
| `api.base.url` | `https://api.practicesoftwaretesting.com` | Public API URL. Not used by the tests as written. |
| `api.content.type` | `application/json` | Default `Content-Type` |
| `api.timeout.connect.ms` / `api.timeout.response.ms` | `10000` / `15000` | HTTP timeouts |
| `*.path` (`user.path`, `cart.path`, `brand.path`, ...) | `/users`, `/carts`, `/brands`, ... | Endpoint prefixes used by the service classes |
| `admin.*`, `customer1.*`, `customer2.*`, `customer3.*` | Default accounts | Email, password, and display name. Override per environment. |
| `ui.testdata.path` | `src/test/resources/testdata/Toolshop-UI-Tests.xlsx` | UI workbook |
| `api.testdata.path` | `src/test/resources/testdata/Toolshop-API-Tests.xlsx` | API workbook |
| `excel.sheet.cases` | `Test Cases` | Sheet name read by both readers |
| `ui.results.path` | `target/test-results/ui-test-cases-results.xlsx` | Where the UI results go |
| `api.results.path` | `target/test-results/api-test-cases-results.xlsx` | Where the API results go |
| `testdata.email.template` | `unique+{timestamp}@example.com` | Email template for generated users |
| `test.retry.count` | `0` | Retry count setting |
| `screenshots.on.failure` | `true` | Save a screenshot when a UI test fails |
| `screenshots.dir` | `docs/screenshots` | Folder for failure screenshots |
| `allure.results.dir` | `target/allure-results` | Allure results folder |

Keep real credentials out of `config.properties`. The file is currently committed, so change any value you do not want shared before pushing.

## Running tests

Run these from the project root.

| Command | Purpose |
|---|---|
| `mvn clean test` | Run everything |
| `mvn test -Dtest='com/toolshop/ui/**/*Tests'` | Run the UI test classes |
| `mvn test -Dtest='com/toolshop/api/**/*Tests'` | Run the API test classes |
| `mvn test -Dtest=CartTests` | Run one class |
| `mvn test -Dtest=CartTests#<methodName>` | Run one method |
| `mvn test -Dgroups=Positive` | Run all Positive tests |
| `mvn test -Dui.headless=true` | Run the UI tests without a browser window |
| `mvn -Dmaven.test.failure.ignore=true test allure:report` | Run everything and build the report even when tests fail |
| `mvn allure:report` | Build the Allure report from the last run |
| `mvn allure:serve` | Build the report and open it in a browser |

Before the first full run, `mvn test -Dtest=<OneClass>` is the quickest way to check that the local app and the workbook are set up.

## Reports, logs, and outputs

| Output | Location |
|---|---|
| Allure results | `target/allure-results/` |
| Allure report | `target/site/allure-maven-plugin/` (the default for `allure-maven`; check `pom.xml` if you have changed it) |
| Surefire reports | `target/surefire-reports/` |
| Logs | Written by `log4j2.xml` to the log file under `target/` |
| API result workbook | `target/test-results/api-test-cases-results.xlsx` |
| UI result workbook | `target/test-results/ui-test-cases-results.xlsx` |
| UI failure screenshots | `docs/screenshots/` |

## Continuous integration

Two workflows live in `.github/workflows/`:

| File | Runs | Triggers |
|---|---|---|
| `toolshop-tests.yml` | API tests, UI tests headless | Push to `main`, pull request, manual |
Each workflow:

1. Checks out the repository and sets up JDK 21, with the Maven cache.
2. Runs its suite against the **public** Toolshop site, by passing the URLs as system properties (`-Dapi.local.url`, `-Dui.local.url`, and `-Dlocal.api.base.url`).
3. Builds the Allure report, even when tests fail.
4. Uploads the Allure report, result workbooks, Surefire reports, logs, and (for UI) screenshots as artifacts.

To run a subset by hand, open **Actions**, choose the workflow, select **Run workflow**, and enter a tag such as `Positive`.

## Adding a test

1. Add the scenario to the **Test Scenarios** sheet, and its cases to **Test Cases** in the matching workbook.
2. Set `Automation` to `Yes`. Give the row a `Parameter Group`, reusing an existing group when the new case has the same shape as the others.
3. Enter the test data with the placeholder syntax above.
4. Write the test in the matching class:
   - API: add the request to the matching `services/` class, then add the test in `api/tests/`.
   - UI: add or update the page object in `ui/pages/`, then add the test in `ui/tests/`.
5. Add `@Tag("Positive")` or `@Tag("Negative")` to the test method, and a feature tag to the class if it does not have one.
6. Run the new test on its own before running the full suite.

## Troubleshooting

- **`Missing config key: <key>`**: the key is not in `config.properties`, and no `-D` value was passed. Add it to the file or pass it on the command line.
- **`Connection refused` on `localhost`**: the local app is not running. Start it, or pass the public URLs with `-Dui.local.url=https://practicesoftwaretesting.com -Dapi.local.url=https://api.practicesoftwaretesting.com`.
- **`IllegalArgumentException` or `NumberFormatException` while loading data**: check the Excel cell. The usual causes are a non-numeric `Expected Status` such as `N/A`, a missing sheet name, or a header that does not match the column names above.
- **No tests run**: the Automation column has no `Yes` rows for that group, or the `-Dtest` / `-Dgroups` filter matches nothing.
- **Allure report missing**: run `mvn allure:report` after `mvn test`, and check that `target/allure-results/` is not empty.
- **Login fails for a default account**: the public demo may have reset its data. Check the account in a browser first.