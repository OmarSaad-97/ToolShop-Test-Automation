package com.toolshop.utilities.testdata;

public record UiTestCaseRow(String tcId, String scenarioId, String title,
                             String testData, String parameterGroup) {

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
