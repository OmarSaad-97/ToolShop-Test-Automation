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
import java.util.Map;

import java.util.function.BiConsumer;

import java.util.stream.Stream;

import static java.util.Map.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("Registration")
public class RegistrationTests extends BaseUiTest {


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

    private static Map<String, String> parseTestData(String raw) {
        Map<String, String> data = new LinkedHashMap<>();
        for (String pair : raw.split(",")) {
            if (pair.isBlank()) continue;
            String[] kv = pair.split(":", 2);
            if (kv.length == 2) {
                data.put(kv[0].trim(), kv[1].trim());
            }
        }
        return data;
    }

    static @NonNull Stream<UiTestCaseRow> RegistrationNegativeCases() {
        return UiExcelTestCases.forParameterGroup("REG_NEG").stream();
    }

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

            Map<String, String> shown = regPage.getShownErrors();
            String field = values.keySet().iterator().next();

            assertTrue(shown.containsKey(field),
                    () -> "Expected an error for " + field + " but shown errors were " + shown);

            status = "PASSED";
        } finally {
            UiExcelTestCases.writeStatus(tc, status);
        }
    }

    static @NonNull Stream<UiTestCaseRow> RegistrationPositiveCases() {
        return UiExcelTestCases.forParameterGroup("REG_POS").stream();
    }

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
