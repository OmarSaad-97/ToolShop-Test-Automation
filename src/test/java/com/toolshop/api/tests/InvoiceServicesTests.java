package com.toolshop.api.tests;

import com.toolshop.api.base.BaseApiTest;
import com.toolshop.api.models.response.cart.NewCartResponse;
import com.toolshop.api.services.Cart;
import com.toolshop.api.services.Invoice;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.enums.Role;
import com.toolshop.utilities.testdata.ApiExcelTestCases;
import com.toolshop.utilities.testdata.ApiTestCaseRow;
import com.toolshop.utilities.testdata.ApiTestResultRecorder;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class InvoiceServicesTests extends BaseApiTest {

    static Stream<ApiTestCaseRow> newInvoicePositiveCases() {return ApiExcelTestCases.forParameterGroup("INV_PAYMENT_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newInvoicePositiveCases")
    @DisplayName("Store new Invoice with Valid Data")
    @Tag("Positive")
    public void newInvoicePositiveTests(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart(Role.CUSTOMER_2);
            Invoice invoice = new Invoice(Role.CUSTOMER_2);
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ApiExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewInvoice(payload);
            ApiTestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> newInvoiceNegativeCases() {return ApiExcelTestCases.forParameterGroup("INV_PAYMENT_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newInvoiceNegativeCases")
    @DisplayName("Store new Invoice with Invalid Data")
    @Tag("Negative")
    public void newInvoiceNegativeTests(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart(Role.CUSTOMER_2);
            Invoice invoice = new Invoice(Role.CUSTOMER_2);
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ApiExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewInvoice(payload);
            ApiTestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> newInvoiceNegativeAuthCases() {return ApiExcelTestCases.forParameterGroup("INV_PAYMENT_Auth").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newInvoiceNegativeAuthCases")
    @DisplayName("Store new Invoice with No Token")
    @Tag("Negative")
    public void newInvoiceNegativeAuthTests(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart(Role.CUSTOMER_2);
            Invoice invoice = new Invoice();
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ApiExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewInvoice(payload);
            ApiTestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> newGuestInvoicePositiveCases() {return ApiExcelTestCases.forParameterGroup("INV_GUEST_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newGuestInvoicePositiveCases")
    @DisplayName("Store new Guest Invoice with No Token")
    @Tag("Positive")
    public void newGuestInvoicePositiveTests(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Invoice invoice = new Invoice();
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ApiExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewGuestInvoice(payload);
            ApiTestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> newGuestInvoiceNegativeCases() {return ApiExcelTestCases.forParameterGroup("INV_GUEST_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("newGuestInvoiceNegativeCases")
    @DisplayName("Store new Guest Invoice with Invalid Data")
    @Tag("Positive")
    public void newGuestInvoiceNegativeTests(ApiTestCaseRow tc)
    {
        try{
            Cart cart = new Cart();
            Invoice invoice = new Invoice();
            String cartId = cart.createCart().as(NewCartResponse.class).getId();
            String payload = ApiExcelTestCases.resolve(tc.requestBody()).replace("<cartId>", cartId);

            Response response = invoice.storeNewGuestInvoice(payload);
            ApiTestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }
}

