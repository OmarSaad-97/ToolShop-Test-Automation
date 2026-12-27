package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.contact.ContactRequest;
import com.toolshop.api.models.request.contact.ContactStatusRequest;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.enums.ContactStatus;
import com.toolshop.utilities.enums.Role;
import io.restassured.response.Response;

import java.io.File;
import java.util.Map;

/**
 * Provides API service methods for managing contact messages.
 *
 * <p>This class encapsulates the Contact endpoints exposed by the toolshop API,
 * including submitting messages, replying to them, attaching files, retrieving
 * messages, and updating message status.</p>
 *
 * <p>Authentication rules differ by endpoint:</p>
 * <ul>
 *   <li>{@link #sendMessage(Object)} and {@link #attachFile(String, File)}
 *       do not require authentication.</li>
 *   <li>{@link #getMessages(int)}, {@link #getMessageById(String)},
 *       {@link #sendReplyMessage(String, ContactRequest)}, and
 *       {@link #setMessageStatus(String, Object)} require an authenticated user.</li>
 * </ul>
 *
 * <p>Message visibility depends on the role of the caller. An {@code admin} sees all
 * messages, and a {@code user} sees only messages related to their account.</p>
 *
 * <p>Message status accepts the values {@code NEW}, {@code ON_HOLD},
 * {@code IN_PROGRESS}, and {@code RESOLVED}.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /messages}</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 * @see ContactRequest
 */
public class Contact extends BaseApi {

    private static final String CONTACTS_BASE_PATH = ConfigReader.get("contact.path");

    public Contact() {
    }

    public Contact(Role role) {
        super(role);
    }

    /**
     * Retrieves a paginated list of contact messages.
     *
     * <p>Endpoint: {@code GET /messages?page={pageNumber}}</p>
     *
     * @param pageNumber page number of the messages to retrieve
     * @return API response containing the requested messages
     */
    public Response getMessages(int pageNumber){
        return get(CONTACTS_BASE_PATH, Map.of("page",pageNumber));
    }

    /**
     * Submits a new contact message.
     *
     * <p>Endpoint: {@code POST /messages}</p>
     *
     * @param contact request body containing the contact message details
     * @return API response containing the created contact message
     */
    public Response sendMessage(Object contact){
        return post(CONTACTS_BASE_PATH, contact);
    }

    /**
     * Attaches a file to an existing contact message.
     *
     * <p>Endpoint: {@code POST /messages/{messageId}/attach-file}</p>
     *
     * <p>The file is uploaded using multipart/form-data.</p>
     *
     * @param messageId unique identifier of the contact message
     * @param file      file to attach to the message
     * @return API response containing the file upload result
     */
    public Response attachFile(String messageId , File file){
        return post(CONTACTS_BASE_PATH+"/" + messageId + "/attach-file", file);
    }

    /**
     * Retrieves a contact message by its unique identifier.
     *
     * <p>Endpoint: {@code GET /messages/{messageId}}</p>
     *
     * @param messageId unique identifier of the contact message
     * @return API response containing the requested message
     */
    public Response getMessageById(String messageId){
        return get(CONTACTS_BASE_PATH+"/"+ messageId);
    }

    /**
     * Submits a reply to an existing contact message.
     *
     * <p>Endpoint: {@code POST /messages/{messageId}/reply}</p>
     *
     * @param messageId unique identifier of the contact message
     * @param contact   request body containing the reply details
     * @return API response containing the submitted reply
     */
    public Response sendReplyMessage(String messageId, ContactRequest contact){
        return post(CONTACTS_BASE_PATH+"/"+ messageId +"/reply",contact);
    }

    /**
     * Updates the status of an existing contact message.
     *
     * <p>Endpoint: {@code PUT /messages/{messageId}/status}</p>
     *
     * @param messageId unique identifier of the contact message
     * @param status    new status for the message
     * @return API response containing the status update result
     */
    public Response setMessageStatus(String messageId, ContactStatus status) {
        return put(CONTACTS_BASE_PATH + "/" + messageId + "/status",
                new ContactStatusRequest(status));
    }

    /**
     * Sends a raw status value without client-side validation.
     *
     * <p>Use this for negative tests, such as an unsupported status string,
     * to confirm the API rejects it.</p>
     *
     * @param messageId unique identifier of the contact message
     * @param status    raw request body, such as a Map or String
     * @return API response containing the status update result
     */
    public Response setMessageStatus(String messageId, Object status) {
        return put(CONTACTS_BASE_PATH + "/" + messageId + "/status", status);
    }

}
