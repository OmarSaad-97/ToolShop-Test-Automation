package com.toolshop.api.tests;

import com.toolshop.api.base.BaseTest;
import com.toolshop.api.models.response.cart.NewCartResponse;
import com.toolshop.api.services.Cart;
import com.toolshop.api.services.Invoice;
import com.toolshop.api.services.Payment;
import com.toolshop.utilities.enums.Role;
import com.toolshop.utilities.testdata.ExcelTestCases;
import com.toolshop.utilities.testdata.TestCaseRow;
import com.toolshop.utilities.testdata.TestResultRecorder;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class InvoiceServicesTests extends BaseTest {

    static Stream<TestCaseRow> newInvoicePositiveCases() {return ExcelTestCases.forParameterGroup("INV_PAYMENT_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newInvoicePositiveCases")
    @DisplayName("Store new Invoice with Valid Data")
    @Tag("Positive")
    public void newInvoicePositiveTests(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart(Role.CUSTOMER_2);
            Invoice invoice = new Invoice(Role.CUSTOMER_2);
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewInvoice(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> newInvoiceNegativeCases() {return ExcelTestCases.forParameterGroup("INV_PAYMENT_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newInvoiceNegativeCases")
    @DisplayName("Store new Invoice with Invalid Data")
    @Tag("Negative")
    public void newInvoiceNegativeTests(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart(Role.CUSTOMER_2);
            Invoice invoice = new Invoice(Role.CUSTOMER_2);
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewInvoice(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> newInvoiceNegativeAuthCases() {return ExcelTestCases.forParameterGroup("INV_PAYMENT_Auth").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newInvoiceNegativeAuthCases")
    @DisplayName("Store new Invoice with No Token")
    @Tag("Negative")
    public void newInvoiceNegativeAuthTests(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart(Role.CUSTOMER_2);
            Invoice invoice = new Invoice();
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewInvoice(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> newGuestInvoicePositiveCases() {return ExcelTestCases.forParameterGroup("INV_GUEST_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newGuestInvoicePositiveCases")
    @DisplayName("Store new Guest Invoice with No Token")
    @Tag("Positive")
    public void newGuestInvoicePositiveTests(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Invoice invoice = new Invoice();
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewGuestInvoice(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> newGuestInvoiceNegativeCases() {return ExcelTestCases.forParameterGroup("INV_GUEST_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newGuestInvoiceNegativeCases")
    @DisplayName("Store new Guest Invoice with Invalid Data")
    @Tag("Positive")
    public void newGuestInvoiceNegativeTests(TestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Invoice invoice = new Invoice();
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewGuestInvoice(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }
}

