package com.toolshop.api.tests;

import com.toolshop.api.base.BaseTest;
import com.toolshop.api.models.request.QueryRequest;
import com.toolshop.api.models.request.payment.PaymentRequest;
import com.toolshop.api.services.Payment;
import com.toolshop.api.services.Product;
import com.toolshop.utilities.testdata.ExcelTestCases;
import com.toolshop.utilities.testdata.TestCaseRow;
import com.toolshop.utilities.testdata.TestResultRecorder;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Map;
import java.util.stream.Stream;

public class PaymentServiceTests extends BaseTest {

    static Stream<TestCaseRow> paymentCheckPositiveCases() {return ExcelTestCases.forParameterGroup("PAY_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("paymentCheckPositiveCases")
    @DisplayName("Search Products by Valid Name using Query")
    @Tag("Positive")
    public void paymentCheckPositiveTests(TestCaseRow tc)
    {
        try{
            Payment payment = new Payment();
            String payload = ExcelTestCases.resolve(tc.requestBody());

            Response response = payment.checkPayment(payload);

            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> paymentCheckNegativeCases() {return ExcelTestCases.forParameterGroup("PAY_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("paymentCheckNegativeCases")
    @DisplayName("Search Products by Valid Name using Query")
    @Tag("Negative")
    public void paymentCheckNegativeTests(TestCaseRow tc)
    {
        try{

            Payment payment = new Payment();
            String payload = ExcelTestCases.resolve(tc.requestBody());

            Response response = payment.checkPayment(payload);

            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

}
