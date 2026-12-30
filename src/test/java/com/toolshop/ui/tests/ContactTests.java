package com.toolshop.ui.tests;

import com.toolshop.ui.base.BaseUiTest;
import com.toolshop.ui.pages.ContactPage;
import com.toolshop.ui.pages.HomePage;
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
import static org.junit.jupiter.api.Assertions.*;

/**
 * Data-driven UI tests for the Contact form, reached from the Home page.
 * <p>
 * Each Excel row holds semicolon-separated {@code key:value} pairs, for example
 * {@code first_name:John;subject:Payments;message:Hello}. Keys map to {@link ContactPage}
 * setters through {@code SETTERS}. An unknown key throws a {@link NullPointerException}.
 * <p>
 * Test groups:
 * <ul>
 *   <li>{@code CONTACT_POS}: valid data. Expects no visible errors and the success message.</li>
 *   <li>{@code CONTACT_NEG}: invalid data. Expects at least one error and no success message.</li>
 * </ul>
 */
@Tag("Contact")
public class ContactTests extends BaseUiTest {

    /**
     * Maps each Excel key to the {@link ContactPage} setter that fills that field.
     */
    private static final Map<String, BiConsumer<ContactPage, String>> SETTERS = Map.ofEntries(
            entry("first_name", ContactPage::setFirstName),
            entry("last_name", ContactPage::setLastName),
            entry("email", ContactPage::setEmail),
            entry("subject", ContactPage::setSubject),
            entry("message", ContactPage::setMessage)
    );

    /**
     * Splits a test-data cell into key/value pairs.
     * <p>
     * Pairs are separated by {@code ;}. Each pair is split at the first {@code :}, and both
     * parts are trimmed. Blank pairs and pairs without a colon are skipped.
     *
     * @param raw the raw cell text, for example {@code "first_name:John;subject:"}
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
     * Supplies the rows for the positive contact test from the {@code CONTACT_POS} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> contactPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CONTACT_POS").stream();
    }

    /**
     * Fills the Contact form with valid data, sends it, and asserts success.
     * <p>
     * Passes only if no validation errors are visible and the success message is displayed.
     * The status cell is set to PASSED only if both assertions succeed.
     *
     * @param tc the Excel row to run
     */
    @ParameterizedTest
    @MethodSource("contactPositiveCases")
    @DisplayName("Send a contact message with valid Data")
    @Tag("Positive")
    public void contactPositiveTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));
            var contactPage =homePage.goToContactPage();
            values.forEach((name, value) -> SETTERS.get(name).accept(contactPage, value));
            contactPage.clickSendBtn();
            contactPage.waitForOutcome();

            List<String> errors = contactPage.getVisibleErrors();
            assertTrue(errors.isEmpty(), () -> "Expected no errors but shown errors were: " + errors);
            assertTrue(contactPage.isSuccessMessageDisplayed(), "Success message was not shown");

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }

    /**
     * Supplies the rows for the negative contact test from the {@code CONTACT_NEG} group.
     *
     * @return one {@link UiTestCaseRow} per Excel row in the group
     */
    static @NonNull Stream<UiTestCaseRow> contactNegativeCases() {
        return UiExcelTestCases.forParameterGroup("CONTACT_NEG").stream();
    }

    /**
     * Fills the Contact form with invalid data, sends it, and asserts rejection.
     * <p>
     * Passes only if the success message is not displayed and at least one validation error is
     * visible. The status cell is set to PASSED only if both assertions succeed.
     *
     * @param tc the Excel row to run
     */
    @ParameterizedTest
    @MethodSource("contactNegativeCases")
    @DisplayName("Send a contact message with invalid Data")
    @Tag("Negative")
    public void contactNegativeTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));

            var contactPage =homePage.goToContactPage();
            values.forEach((name, value) -> SETTERS.get(name).accept(contactPage, value));
            contactPage.clickSendBtn();
            contactPage.waitForOutcome();

            List<String> errors = contactPage.getVisibleErrors();

            assertAll(
                    () -> assertFalse(contactPage.isSuccessMessageDisplayed(),
                            "Success message was shown for invalid input"),
                    () -> assertFalse(errors.isEmpty(),
                            "Expected at least one validation error but none were shown")
            );

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }

    }







}