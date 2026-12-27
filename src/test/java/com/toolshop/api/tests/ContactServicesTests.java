package com.toolshop.api.tests;

import com.toolshop.api.base.BaseTest;
import com.toolshop.api.models.request.contact.ContactRequest;
import com.toolshop.api.models.request.contact.ContactStatusRequest;
import com.toolshop.api.models.response.cart.NewCartResponse;
import com.toolshop.api.models.response.contact.ContactGetResponse;
import com.toolshop.api.models.response.contact.ContactResponse;
import com.toolshop.api.services.Cart;
import com.toolshop.api.services.Contact;
import com.toolshop.api.services.Invoice;
import com.toolshop.api.services.User;
import com.toolshop.utilities.enums.ContactStatus;
import com.toolshop.utilities.enums.Role;
import com.toolshop.utilities.testdata.ExcelTestCases;
import com.toolshop.utilities.testdata.TestCaseRow;
import com.toolshop.utilities.testdata.TestResultRecorder;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class ContactServicesTests extends BaseTest {

    static Stream<TestCaseRow> senMessagePositiveCases() {return ExcelTestCases.forParameterGroup("MSG_CREATE_POS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("senMessagePositiveCases")
    @DisplayName("Send a Message with Valid Details")
    @Tag("Positive")
    public void senMessagePositiveTests(TestCaseRow tc)
    {
        try{
            Contact cart = new Contact(Role.CUSTOMER_2);
            String payload = ExcelTestCases.resolve(tc.requestBody());

            Response response = cart.sendMessage(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> sendMessageNegativeCases() {return ExcelTestCases.forParameterGroup("MSG_CREATE_NEG").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("sendMessageNegativeCases")
    @DisplayName("Send a Message with Invalid Details")
    @Tag("Positive")
    public void sendMessageNegativeTests(TestCaseRow tc)
    {
        try{
            Contact cart = new Contact(Role.CUSTOMER_2);
            String payload = ExcelTestCases.resolve(tc.requestBody());

            Response response = cart.sendMessage(payload);
            TestResultRecorder.verifyStatus(tc, response);

        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }


    static Stream<TestCaseRow> changeMsgStatusCases() {return ExcelTestCases.forParameterGroup("MSG_STATUS").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("changeMsgStatusCases")
    @DisplayName("Change Message Status")
    @Tag("Positive")
    public void changeMsgStatusTests(TestCaseRow tc)
    {
        try{
            Contact contact = new Contact(Role.CUSTOMER_2);
            String payload = ExcelTestCases.resolve(tc.requestBody());
            ContactRequest rqst = new ContactRequest("john","doe@example.com","QA Test","something is wrong");

            ContactResponse msg = contact.sendMessage(rqst).jsonPath().getObject(".", ContactResponse.class);
            String msgId = msg.getId();

            Response response = contact.setMessageStatus(msgId, payload);
            String msgStatusNew = msg.getStatus();

            TestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

    static Stream<TestCaseRow> adminViewMsgCases() {return ExcelTestCases.forParameterGroup("MSG_ADMIN").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("adminViewMsgCases")
    @DisplayName("Admin can view all messages")
    @Tag("Positive")
    public void adminViewMsgTests(TestCaseRow tc)
    {
        try{
            Contact contact = new Contact(Role.ADMIN);
            String payload = ExcelTestCases.resolve(tc.requestBody());

            Response response = contact.getMessages(1);

            TestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }


    static Stream<TestCaseRow> customerViewMsgCases() {return ExcelTestCases.forParameterGroup("MSG_CUST").stream();}

    @ParameterizedTest(name = "{0}")
    @MethodSource("customerViewMsgCases")
    @DisplayName("Customers can view their messages")
    @Tag("Positive")
    public void customerViewMsgTests(TestCaseRow tc)
    {
        try{
            Contact contact = new Contact(Role.CUSTOMER_2);

            ContactRequest requestMsg = new ContactRequest("john","doe@example.com","QA Test","something is wrong");


            ContactResponse msg = contact.sendMessage(requestMsg).jsonPath().getObject(".", ContactResponse.class);
            String msgId = msg.getId();

            Response response = contact.getMessages(1);

            TestResultRecorder.verifyStatus(tc, response);


        } catch (Throwable t) {
            TestResultRecorder.recordError(tc, t.toString());
            throw t;
        }

    }

}
