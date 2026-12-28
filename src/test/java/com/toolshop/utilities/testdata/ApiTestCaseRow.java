package com.toolshop.utilities.testdata;

/**
 * One automated test case row read from the "Test Cases" sheet of the API test workbook.
 *
 * <p>Each instance is an immutable snapshot of a single row. Values are already converted
 * to their Java types, so tests can use them without further parsing.
 *
 * @param tcId                 the Test Case ID, e.g. {@code TC-REG-001}
 * @param scenarioId           the Scenario ID the case belongs to, e.g. {@code TS-REG-01}
 * @param operationId          the Operation ID used to select a service method, e.g. {@code REGISTER}
 * @param title                the Test Case Title, used in reports
 * @param method               the HTTP method, e.g. {@code POST}, {@code GET}
 * @param endpoint             the API path relative to the base URL, e.g. {@code /users/register}
 * @param requestBody  the raw request body (POST/PUT/PATCH) or query parameters (GET/DELETE)
 *                             as written in the sheet, before placeholders are resolved
 * @param expectedStatus       the expected HTTP status code, e.g. {@code 201}
 * @param parameterGroup       the group this row belongs to; rows sharing a group run as one
 *                             parameterized test
 */
public record ApiTestCaseRow(String tcId, String scenarioId, String operationId, String title,
                             String method, String endpoint, String requestParameter, String requestBody,
                             int expectedStatus, String parameterGroup) {

    /**
     * Returns the Test Case ID.
     *
     * <p>JUnit uses this value as the display name of each parameterized invocation, so the
     * report shows {@code TC-REG-001} rather than the full record contents.
     *
     * @return the Test Case ID
     */
    @Override
    public String toString() { return tcId + " - " + title; } // clean JUnit display names
}

