package com.toolshop.ui.tests;

import com.toolshop.ui.base.BaseUiTest;
import com.toolshop.ui.pages.RegistrationPage;
import com.toolshop.ui.pages.SignInPage;
import com.toolshop.utilities.testdata.UiExcelTestCases;
import com.toolshop.utilities.testdata.UiTestCaseRow;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import java.util.function.BiConsumer;

import java.util.stream.Stream;

import static java.util.Map.entry;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Data-driven UI tests for the Register form, reached from Sign in, then Register.
 * <p>
 * Each Excel row holds a semicolon-separated list of {@code key:value} pairs, for example
 * {@code first_name:John;last_name:Doe;country:Germany}. Each key is mapped to a
 * {@link RegistrationPage} setter in {@code SETTERS}. A key with no matching setter throws
 * a {@link NullPointerException}.
 * <p>
 * Test groups:
 * <ul>
 *   <li>{@code REG_NEG}: invalid data. Expects at least one validation error.</li>
 *   <li>{@code REG_POS}: valid data. Expects the app to redirect to Sign in.</li>
 * </ul>
 */
@Tag("Registration")
public class RegistrationTests extends BaseUiTest {


    /**
     * Maps each Excel key to the {@link RegistrationPage} setter that fills that field.
     * Keys are the test-data names, not HTML ids.
     */
    private static final Map<String, BiConsumer<RegistrationPage, String>> SETTERS = Map.ofEntries(
            entry("first_name", RegistrationPage::setFirstName),
            entry("last_name", RegistrationPage::setLastName),
            entry("dob", RegistrationPage::setDob),
            entry("country", RegistrationPage::setCountry),
            entry("postal_code", RegistrationPage::setPostalCode),
            entry("house_number", RegistrationPage::setHouseNumber),
            entry("state", RegistrationPage::setState),
            entry("city", RegistrationPage::setCity),
            entry("street", RegistrationPage::setStreet),
            entry("phone", RegistrationPage::setPhone),
            entry("email", RegistrationPage::setEmail),
            entry("password", RegistrationPage::setPassword)
    );

    /**
     * Splits a test-data cell into key/value pairs.
     * <p>
     * Pairs are separated by {@code ;}. Each pair is split at the first {@code :}, and both
     * parts are trimmed. Blank pairs and pairs without a colon are skipped. An empty value
     * such as {@code country:} is kept as an empty string.
     *
     * @param raw the raw cell text, for example {@code "first_name:John;country:"}
     * @return the pairs in their original order
     */
    private static Map<String, String> parseTestData(String raw) {
        Map<String, String> data = new LinkedHashMap<>();
        for (String pair : raw.split(";")) {
            if (pair.isBlank()) continue;
            String[] kv = pair.split(":", 2);
            if (kv.length == 2) {
                data.put(kv[0].trim(), kv[1].trim());
            }
        }
        return data;
    }

    /**
     * Supplies the rows for the negative registration test from the {@code REG_NEG} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> RegistrationNegativeCases() {
        return UiExcelTestCases.forParameterGroup("REG_NEG").stream();
    }

    /**
     * Submits the registration form with invalid data and asserts that validation errors appear.
     * <p>
     * Steps: open Register, fill the fields from the row, submit, wait up to 2 seconds for an
     * outcome, then check for visible errors. The status cell is set to PASSED only if the
     * assertion succeeds.
     * <p>
     * The failure message names the first key in the row. That is not necessarily the field
     * under test if the row lists fields in a different order.
     *
     * @param tc the Excel row to run
     */
    @ParameterizedTest
    @MethodSource("RegistrationNegativeCases")
    @DisplayName("Register using invalid data")
    @Tag("Negative")
    void registrationNegativeTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));

            var regPage =homePage.goToSignInPage().clickRegisterLink();

            values.forEach((name, value) -> SETTERS.get(name).accept(regPage, value));
            regPage.clickSubmitBtn();

            String field = values.keySet().iterator().next();
            regPage.waitForOutcome();

            List<String> errors = regPage.getVisibleErrors();

            assertFalse(errors.isEmpty(),
                    () -> "Expected an error for " + field + " but shown errors were " + errors);

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }
    }

    /**
     * Supplies the rows for the positive registration test from the {@code REG_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> RegistrationPositiveCases() {
        return UiExcelTestCases.forParameterGroup("REG_POS").stream();
    }

    /**
     * Registers a new user with valid data and asserts that the app redirects to Sign in.
     * <p>
     * Steps: open Register, fill the fields from the row, submit, then check that the
     * {@link SignInPage} loads. The status cell is set to PASSED only if that check succeeds.
     *
     * @param tc the Excel row to run
     */
    @ParameterizedTest
    @MethodSource("RegistrationPositiveCases")
    @DisplayName("Register using valid data")
    @Tag("Positive")
    void registrationPositiveTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));

            var regPage =homePage.goToSignInPage().clickRegisterLink();

            values.forEach((name, value) -> SETTERS.get(name).accept(regPage, value));
            SignInPage signInPage = regPage.clickSubmitBtn();

            assertTrue(signInPage.isLoaded(),
                    "Sign-in page was not loaded");

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }
    }



}