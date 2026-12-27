package com.toolshop.api.tests;

import com.toolshop.api.base.BaseTest;
import com.toolshop.api.base.TokenManager;
import com.toolshop.api.models.request.user.Address;
import com.toolshop.api.models.request.user.LoginRequest;
import com.toolshop.api.models.request.user.UserRequest;
import com.toolshop.api.models.response.LoginResponse;
import com.toolshop.api.models.response.UserResponse;
import com.toolshop.api.services.User;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.enums.Role;
import com.toolshop.utilities.testdata.ExcelTestCases;
import com.toolshop.utilities.testdata.TestCaseRow;
import com.toolshop.utilities.testdata.TestResultRecorder;
import io.qameta.allure.Feature;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Map;
import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Feature("User registration")
class UserServiceTests extends BaseTest {

    static Stream<TestCaseRow> registrationPositiveCases() {return ExcelTestCases.forParameterGroup("REG_POSITIVE").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("registrationPositiveCases")
    @DisplayName("Register a user with valid data")
    @Tag("Positive")
    void registerUserPositive(TestCaseRow tc) {
        try {

            User userService = new User();
            String payload = ExcelTestCases.resolve(tc.requestBody());
            Response response = userService.register(payload);
            TestResultRecorder.verifyStatus(tc, response);   // records, then asserts

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

    static Stream<TestCaseRow> registrationNegativeCases() {return ExcelTestCases.forParameterGroup("REG_NEGATIVE").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("registrationNegativeCases")
    @DisplayName("Register a user with invalid data")
    void registerUserNegative(TestCaseRow tc) {
        try {
            User userService = new User();
            String payload = ExcelTestCases.resolve(tc.requestBody());
            Response response = userService.register(payload);
            TestResultRecorder.verifyStatus(tc, response);   // records, then asserts

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

    static Stream<TestCaseRow> logNegativeCases() {return ExcelTestCases.forParameterGroup("LOG_NEGATIVE").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("logNegativeCases")
    @DisplayName("Login with invalid Data")
    void logNegative(TestCaseRow tc) {
        try {
            User userService = new User();
            String payload = ExcelTestCases.resolve(tc.requestBody());
            Response response = userService.login(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

    static Stream<TestCaseRow> logPositiveCases() {return ExcelTestCases.forParameterGroup("LOG_POSITIVE").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("logPositiveCases")
    @DisplayName("Login with valid Data")
    @Tag("Positive")
    void logPositive(TestCaseRow tc) {
        try {
            User userService = new User();
            String payload = ExcelTestCases.resolve(tc.requestBody());
            Response response = userService.login(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }


    static Stream<TestCaseRow> userGetCases() {
        return ExcelTestCases.forParameterGroup("USER_GET").stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("userGetCases")
    @DisplayName("View User Information By ID")
    void userGet(TestCaseRow tc) {
        try {
            User user = new User(Role.CUSTOMER_1);
            String userId = user.getMe().jsonPath().getObject(".",UserResponse.class).getId();

            Response response = user.getUserById(userId);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

    static Stream<TestCaseRow> userMeCases() {
        return ExcelTestCases.forParameterGroup("USER_ME").stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("userMeCases")
    @DisplayName("View Current User Information")
    void userMe(TestCaseRow tc) {
        try {
            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<token>",TokenManager.getToken(Role.CUSTOMER_3));
            RequestSpecification spec = given()
                    .baseUri(ConfigReader.get("api.base.url"))
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .header("Authorization", payload);

            Response response = spec.get("/users/me");

            TestResultRecorder.verifyStatus(tc, response);
        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

    static Stream<TestCaseRow> userLogoutCases() {
        return ExcelTestCases.forParameterGroup("USER_LOGOUT").stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("userLogoutCases")
    @DisplayName("Logout invalidates the Session")
    void userLogout(TestCaseRow tc) {
        try {

            User user = new User(Role.CUSTOMER_1);
            Response response = user.logout();

            Response newStatus = user.getMe();
            TestResultRecorder.verifyStatus(tc, response);
            assertEquals(401, newStatus.getStatusCode());

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }



    static Stream<TestCaseRow> userPasswordCases() {return ExcelTestCases.forParameterGroup("USER_PASSWORD").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("userPasswordCases")
    @DisplayName("USER_PASSWORD")
    void userPassword(TestCaseRow tc) {
        try {

            User user = new User(Role.CUSTOMER_1);
            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<test user password>",ConfigReader.get("customer1.password"));
            Response response = user.changePassword(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

    static Stream<TestCaseRow> userPatchCases() {
        return ExcelTestCases.forParameterGroup("USER_PATCH").stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("userPatchCases")
    @DisplayName("Partially update phone only")
    void userPatch(TestCaseRow tc) {
        try {

            User user = new User(Role.ADMIN);
            String payload = ExcelTestCases.resolve(tc.requestBody());
            UserResponse userR = user.getMe().jsonPath().getObject(".", UserResponse.class);
            String id = userR.getId();
            Response response = user.partiallyUpdateUserById(id, payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

    static Stream<TestCaseRow> userRefreshCases() {
        return ExcelTestCases.forParameterGroup("USER_REFRESH").stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("userRefreshCases")
    @DisplayName("USER_REFRESH")
    @Tag("Positive")
    void userRefresh(TestCaseRow tc) {
        try {
            User user = new User(Role.CUSTOMER_2);
            Response response = user.refresh();
            TestResultRecorder.verifyStatus(tc, response);
        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

    static Stream<TestCaseRow> userUpdateCases() {
        return ExcelTestCases.forParameterGroup("USER_UPDATE").stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("userUpdateCases")
    @DisplayName("Update own profile")
    void userUpdate(TestCaseRow tc) {
        try {

            User userService = new User();
            userService.register(new UserRequest("Max","Luther",
                    new Address("st10","21","city","state","country","12345"),"1234556789",
                    "1997-12-12","Pass-1230","QA@example.com"));
            String token = userService.login(new LoginRequest("QA@example.com","Pass-1230")).jsonPath().getObject(".", LoginResponse.class)
                    .getAccess_token();

            String userId = userService.getMe(token).jsonPath().getObject(".", UserResponse.class).getId();

            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<test user email>","QA@example.com")
                    .replace("<test user password>","Pass-1230");

            String pathParam = ExcelTestCases.resolve(tc.requestParameter());
            if (!pathParam.isBlank()){userId = pathParam;}


            Response response = userService.updateUserById(token,userId,payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }
    }

















}
