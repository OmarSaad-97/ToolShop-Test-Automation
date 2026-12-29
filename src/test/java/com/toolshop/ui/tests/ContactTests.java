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

@Tag("Contact")
public class ContactTests extends BaseUiTest {

    private static final Map<String, BiConsumer<ContactPage, String>> SETTERS = Map.ofEntries(
            entry("first_name", ContactPage::setFirstName),
            entry("last_name", ContactPage::setLastName),
            entry("email", ContactPage::setEmail),
            entry("subject", ContactPage::setSubject),
            entry("message", ContactPage::setMessage)
    );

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

    static @NonNull Stream<UiTestCaseRow> contactPositiveCases() {
        return UiExcelTestCases.forParameterGroup("CONTACT_POS").stream();
    }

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

    static @NonNull Stream<UiTestCaseRow> contactNegativeCases() {
        return UiExcelTestCases.forParameterGroup("CONTACT_NEG").stream();
    }

    @ParameterizedTest
    @MethodSource("contactNegativeCases")
    @DisplayName("Send a contact message with invalid Data")
    @Tag("Negative")
    public void contactNegativeTests(UiTestCaseRow tc) {

        String status = "FAILED";
        try {

            Map<String, String> values = parseTestData(UiExcelTestCases.resolve(tc.testData()));

            // The field under test is always the first key in the row.
            String fieldUnderTest = values.keySet().iterator().next();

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
