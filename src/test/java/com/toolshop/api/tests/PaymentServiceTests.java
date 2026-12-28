package com.toolshop.api.tests;

import com.toolshop.api.base.BaseApiTest;
import com.toolshop.api.services.Payment;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.testdata.ApiExcelTestCases;
import com.toolshop.utilities.testdata.ApiTestCaseRow;
import com.toolshop.utilities.testdata.ApiTestResultRecorder;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class PaymentServiceTests extends BaseApiTest {



    static Stream<ApiTestCaseRow> paymentCheckPositiveCases() {return ApiExcelTestCases.forParameterGroup("PAY_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("paymentCheckPositiveCases")
    @DisplayName("Search Products by Valid Name using Query")
    @Tag("Positive")
    public void paymentCheckPositiveTests(ApiTestCaseRow tc)
    {
        try{
            Payment payment = new Payment();
            String payload = ApiExcelTestCases.resolve(tc.requestBody());

            Response response = payment.checkPayment(payload);

            ApiTestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> paymentCheckNegativeCases() {return ApiExcelTestCases.forParameterGroup("PAY_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("paymentCheckNegativeCases")
    @DisplayName("Search Products by Valid Name using Query")
    @Tag("Negative")
    public void paymentCheckNegativeTests(ApiTestCaseRow tc)
    {
        try{

            Payment payment = new Payment();
            String payload = ApiExcelTestCases.resolve(tc.requestBody());

            Response response = payment.checkPayment(payload);

            ApiTestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

}
