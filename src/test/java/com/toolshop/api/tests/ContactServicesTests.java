package com.toolshop.api.tests;

import com.toolshop.api.base.BaseApiTest;
import com.toolshop.api.models.request.contact.ContactRequest;
import com.toolshop.api.models.response.contact.ContactResponse;
import com.toolshop.api.services.Contact;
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

public class ContactServicesTests extends BaseApiTest {

    static Stream<ApiTestCaseRow> senMessagePositiveCases() {return ApiExcelTestCases.forParameterGroup("MSG_CREATE_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("senMessagePositiveCases")
    @DisplayName("Send a Message with Valid Details")
    @Tag("Positive")
    public void senMessagePositiveTests(ApiTestCaseRow tc)
    {
        try{
            Contact cart = new Contact(Role.CUSTOMER_2);
            String payload = ApiExcelTestCases.resolve(tc.requestBody());

            Response response = cart.sendMessage(payload);
            ApiTestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> sendMessageNegativeCases() {return ApiExcelTestCases.forParameterGroup("MSG_CREATE_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("sendMessageNegativeCases")
    @DisplayName("Send a Message with Invalid Details")
    @Tag("Positive")
    public void sendMessageNegativeTests(ApiTestCaseRow tc)
    {
        try{
            Contact cart = new Contact(Role.CUSTOMER_2);
            String payload = ApiExcelTestCases.resolve(tc.requestBody());

            Response response = cart.sendMessage(payload);
            ApiTestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }


    static Stream<ApiTestCaseRow> changeMsgStatusCases() {return ApiExcelTestCases.forParameterGroup("MSG_STATUS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("changeMsgStatusCases")
    @DisplayName("Change Message Status")
    @Tag("Positive")
    public void changeMsgStatusTests(ApiTestCaseRow tc)
    {
        try{
            Contact contact = new Contact(Role.CUSTOMER_2);
            String payload = ApiExcelTestCases.resolve(tc.requestBody());
            ContactRequest rqst = new ContactRequest("john","doe@example.com","QA Test","something is wrong");

            ContactResponse msg = contact.sendMessage(rqst).jsonPath().getObject(".", ContactResponse.class);
            String msgId = msg.getId();

            Response response = contact.setMessageStatus(msgId, payload);
            String msgStatusNew = msg.getStatus();

            ApiTestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<ApiTestCaseRow> adminViewMsgCases() {return ApiExcelTestCases.forParameterGroup("MSG_ADMIN").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("adminViewMsgCases")
    @DisplayName("Admin can view all messages")
    @Tag("Positive")
    public void adminViewMsgTests(ApiTestCaseRow tc)
    {
        try{
            Contact contact = new Contact(Role.ADMIN);
            String payload = ApiExcelTestCases.resolve(tc.requestBody());

            Response response = contact.getMessages(1);

            ApiTestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }


    static Stream<ApiTestCaseRow> customerViewMsgCases() {return ApiExcelTestCases.forParameterGroup("MSG_CUST").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("customerViewMsgCases")
    @DisplayName("Customers can view their messages")
    @Tag("Positive")
    public void customerViewMsgTests(ApiTestCaseRow tc)
    {
        try{
            Contact contact = new Contact(Role.CUSTOMER_2);

            ContactRequest requestMsg = new ContactRequest("john","doe@example.com","QA Test","something is wrong");


            ContactResponse msg = contact.sendMessage(requestMsg).jsonPath().getObject(".", ContactResponse.class);
            String msgId = msg.getId();

            Response response = contact.getMessages(1);

            ApiTestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            ApiTestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

}
