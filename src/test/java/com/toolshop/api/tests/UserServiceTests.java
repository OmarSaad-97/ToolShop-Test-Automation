package com.toolshop.api.tests;

import com.toolshop.api.base.BaseTest;
import com.toolshop.api.services.User;
import com.toolshop.utilities.testdata.ExcelTestCases;
import com.toolshop.utilities.testdata.TestCaseRow;
import com.toolshop.utilities.testdata.TestResultRecorder;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Feature("User registration")
class UserServiceTests extends BaseTest {


    private final User userService = new User();

    static Stream<TestCaseRow> registrationPositiveCases() {
        return ExcelTestCases.forParameterGroup("REG_POSITIVE").stream();
    }

    static Stream<TestCaseRow> registrationNegativeCases() {
        return ExcelTestCases.forParameterGroup("REG_NEGATIVE").stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("registrationPositiveCases")
    @DisplayName("Register a user with valid data")
    void registerUserPositive(TestCaseRow tc) {
        try {

            String payload = ExcelTestCases.resolve(tc.requestBodyOrParams());
            Response response = userService.register(payload);
            TestResultRecorder.verifyStatus(tc, response);   // records, then asserts

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("registrationNegativeCases")
    @DisplayName("Register a user with invalid data")
    void registerUserNegative(TestCaseRow tc) {
        try {

            String payload = ExcelTestCases.resolve(tc.requestBodyOrParams());
            Response response = userService.register(payload);
            TestResultRecorder.verifyStatus(tc, response);   // records, then asserts

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }
}
