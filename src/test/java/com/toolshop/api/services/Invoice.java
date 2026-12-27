package com.toolshop.api.services;

import com.toolshop.api.base.BaseApi;
import com.toolshop.api.models.request.QueryRequest;
import com.toolshop.api.models.request.invoice.GuestInvoiceRequest;
import com.toolshop.api.models.request.invoice.InvoiceRequest;
import com.toolshop.api.models.request.invoice.InvoiceStatusRequest;
import com.toolshop.utilities.config.ConfigReader;
import com.toolshop.utilities.enums.Role;
import io.restassured.response.Response;

import java.util.Map;

/**
 * Provides API service methods for managing invoices.
 *
 * <p>This class encapsulates the Invoice endpoints exposed by the toolshop API. It covers
 * creating invoices for signed-in users and for guests, retrieving and updating invoices,
 * downloading invoice PDFs and checking their generation status, updating invoice status,
 * and searching.</p>
 *
 * <p>Most endpoints require an authenticated user. An {@code admin} sees all invoices,
 * and a {@code user} sees only their own. The guest checkout endpoint
 * ({@link #storeNewGuestInvoice(GuestInvoiceRequest)}) does not require authentication.</p>
 *
 * <p>Invoice numbers and invoice IDs are different identifiers. Most methods take the
 * invoice ID, but the PDF download methods take the invoice number.</p>
 *
 * <p>Search is performed on the {@code invoice_number}, {@code billing_street}, and
 * {@code status} columns. The GET search sends the phrase as {@code q}, and the QUERY
 * search sends the same key in a JSON body.</p>
 *
 * <p>All HTTP requests are delegated to {@link BaseApi}, which handles
 * the underlying request execution and common API configuration.</p>
 *
 * <p>Base endpoint: {@code /invoices}</p>
 *
 * @author &lt;Omar Saad&gt;
 * @version 1.0
 * @see BaseApi
 * @see InvoiceRequest
 * @see GuestInvoiceRequest
 * @see InvoiceStatusRequest
 */
public class Invoice extends BaseApi {

    /** Base path for all Invoice API endpoints. */
    private static final String INVOICE_PATH = ConfigReader.get("invoice.path");

    public Invoice() {
    }

    public Invoice(Role role) {
        super(role);
    }

    // -------------------------------------------------------------------------
    // Invoice Retrieval
    // -------------------------------------------------------------------------

    /**
     * Retrieves a page of invoices.
     *
     * <p>Endpoint: {@code GET /invoices?page={pageNumber}}</p>
     *
     * <p>Requires an authenticated user. An {@code admin} receives all invoices, and a
     * {@code user} receives only their own. The response is paginated and contains
     * {@code current_page}, {@code data}, {@code from}, {@code last_page},
     * {@code per_page}, {@code to}, and {@code total}.</p>
     *
     * @param pageNumber page number to retrieve
     * @return API response containing a page of invoices
     */
    public Response getAllInvoices(int pageNumber){
        return get(INVOICE_PATH, Map.of("page", pageNumber));
    }

    /**
     * Retrieves a specific invoice by its unique identifier.
     *
     * <p>Endpoint: {@code GET /invoices/{invoiceId}}</p>
     *
     * <p>Requires an authenticated user. Returns {@code 200} with an {@code InvoiceResponse},
     * {@code 401} when the user is not authenticated, and {@code 404} when no invoice matches
     * the ID.</p>
     *
     * @param invoiceId unique identifier of the invoice
     * @return API response containing the requested invoice
     */
    public Response getInvoiceById(String invoiceId){
        return get(INVOICE_PATH + "/" + invoiceId);
    }

    // -------------------------------------------------------------------------
    // Invoice Creation
    // -------------------------------------------------------------------------

    /**
     * Creates a new invoice for the authenticated user.
     *
     * <p>Endpoint: {@code POST /invoices}</p>
     *
     * <p>Requires an authenticated user. The billing fields, {@code payment_method}, and
     * {@code payment_details} are required. Returns {@code 200} with an {@code InvoiceResponse}.
     * Returns {@code 401} when the user is not authenticated and {@code 422} when the server
     * cannot process the content.</p>
     *
     * @param invoiceRequest request body containing the billing, payment, and cart details
     * @return API response containing the created invoice
     */
    public Response storeNewInvoice(Object invoiceRequest){
        return post(INVOICE_PATH, invoiceRequest);
    }

    /**
     * Creates a new invoice for a guest checkout.
     *
     * <p>Endpoint: {@code POST /invoices/guest}</p>
     *
     * <p>Does not require authentication. The request contains the same billing and payment
     * fields as a regular invoice, plus optional guest details: {@code guest_email},
     * {@code guest_first_name}, and {@code guest_last_name}. Returns {@code 200} with an
     * {@code InvoiceResponse} and {@code 422} when the server cannot process the content.</p>
     *
     * @param guestInvoiceRequest request body containing the billing, payment, and guest details
     * @return API response containing the created invoice
     */
    public Response storeNewGuestInvoice(Object guestInvoiceRequest){
        return post(INVOICE_PATH + "/guest", guestInvoiceRequest);
    }

    // -------------------------------------------------------------------------
    // Invoice Management
    // -------------------------------------------------------------------------

    /**
     * Replaces all editable information for a specific invoice.
     *
     * <p>Endpoint: {@code PUT /invoices/{invoiceId}}</p>
     *
     * <p>Requires an authenticated user. This is a full update, so send the complete invoice
     * body. Use {@link #partiallyUpdateInvoice(String, InvoiceRequest)} to change only some
     * fields. Returns the common update response on success, {@code 401} when the user is not
     * authenticated, {@code 404} when the invoice does not exist, and {@code 422} when the
     * server cannot process the content.</p>
     *
     * @param invoiceId      unique identifier of the invoice to update
     * @param invoiceRequest request body containing the updated invoice details
     * @return API response indicating the result of the update
     */
    public Response updateInvoice(String invoiceId, InvoiceRequest invoiceRequest){
        return put(INVOICE_PATH + "/" + invoiceId, invoiceRequest);
    }

    /**
     * Partially updates a specific invoice.
     *
     * <p>Endpoint: {@code PATCH /invoices/{invoiceId}}</p>
     *
     * <p>Requires an authenticated user. Only the fields to change need to be included in the
     * request body. Returns the common update response on success, {@code 401} when the user is
     * not authenticated, {@code 404} when the invoice does not exist, and {@code 422} when the
     * server cannot process the content.</p>
     *
     * @param invoiceId      unique identifier of the invoice to update
     * @param invoiceRequest request body containing only the fields to update
     * @return API response indicating the result of the update
     */
    public Response partiallyUpdateInvoice(String invoiceId, InvoiceRequest invoiceRequest){
        return patch(INVOICE_PATH + "/" + invoiceId, invoiceRequest);
    }

    /**
     * Updates the status of a specific invoice.
     *
     * <p>Endpoint: {@code PUT /invoices/{invoiceId}/status}</p>
     *
     * <p>Requires an authenticated user. The {@code status} must be one of
     * {@code AWAITING_FULFILLMENT}, {@code ON_HOLD}, {@code AWAITING_SHIPMENT}, {@code SHIPPED},
     * or {@code COMPLETED}. The optional {@code status_message} must be between 5 and 50
     * characters when provided. Returns the common update response on success, {@code 401} when
     * the user is not authenticated, {@code 404} when the invoice does not exist, and
     * {@code 422} when the server cannot process the content.</p>
     *
     * @param invoiceId            unique identifier of the invoice
     * @param invoiceStatusRequest request body containing the new status and optional message
     * @return API response indicating the result of the status update
     */
    public Response updateInvoiceStatus(String invoiceId, InvoiceStatusRequest invoiceStatusRequest){
        return put(INVOICE_PATH + "/" + invoiceId + "/status",invoiceStatusRequest);
    }

    // -------------------------------------------------------------------------
    // PDF Download
    // -------------------------------------------------------------------------

    /**
     * Downloads the generated PDF of a specific invoice.
     *
     * <p>Endpoint: {@code GET /invoices/{invoice_number}/download-pdf}</p>
     *
     * <p>Requires an authenticated user. The path takes the invoice number, not the invoice ID.
     * The PDF must already be generated, so check {@link #downloadPDFStatus(String)} first.
     * Returns {@code 401} when the user is not authenticated and {@code 404} when no invoice
     * matches the number.</p>
     *
     * <p>The spec describes the success response as {@code InvoiceResponse} rather than a file.
     * Confirm the content type of the live response before writing a test that expects a PDF.</p>
     *
     * @param invoiceNumber invoice number, such as {@code INV-2026-0001}
     * @return API response for the PDF download
     */
    public Response downloadPDF(String invoiceNumber){
        return get(INVOICE_PATH + "/" + invoiceNumber + "/download-pdf");
    }

    /**
     * Retrieves the generation status of the PDF for a specific invoice.
     *
     * <p>Endpoint: {@code GET /invoices/{invoice_number}/download-pdf-status}</p>
     *
     * <p>Requires an authenticated user. The status is one of {@code INITIATED},
     * {@code IN_PROGRESS}, or {@code COMPLETED}. Poll this endpoint until the status is
     * {@code COMPLETED} before calling {@link #downloadPDF(String)}. Returns {@code 401} when
     * the user is not authenticated and {@code 404} when no invoice matches the number.</p>
     *
     * @param invoiceNumber invoice number, such as {@code INV-2026-0001}
     * @return API response containing the PDF generation status
     */
    public Response downloadPDFStatus(String invoiceNumber){
        return get(INVOICE_PATH + "/" + invoiceNumber + "/download-pdf-status");
    }

    // -------------------------------------------------------------------------
    // Invoice Search
    // -------------------------------------------------------------------------

    /**
     * Searches for invoices matching a phrase, with pagination.
     *
     * <p>Endpoint: {@code GET /invoices/search?q={query}&page={page}}</p>
     *
     * <p>Requires an authenticated user. The search is performed on the {@code invoice_number},
     * {@code billing_street}, and {@code status} columns. The {@code q} parameter is required,
     * and {@code page} is optional. This method always sends {@code page}, so the value
     * {@code 0} is sent when the caller passes no real page.</p>
     *
     * @param query search phrase to match against invoice fields
     * @param page  page number to retrieve
     * @return API response containing the matching invoices
     */
    public Response searchInvoices(String query,  int page) {
        return get(INVOICE_PATH +"/search" , Map.of("q", query, "page", page));

    }

    /**
     * Searches for invoices using criteria sent in a JSON request body.
     *
     * <p>Endpoint: {@code QUERY /invoices/search}</p>
     *
     * <p>This is the HTTP QUERY variant (RFC 10008) of {@code GET /invoices/search}. The body
     * uses the same keys as the GET query parameters, for example {@code {"q": "INV-2026",
     * "page": "1"}}. The {@code q} key is required. The request must use {@code application/json},
     * otherwise the API returns {@code 415 Unsupported Media Type}. Requires an authenticated
     * user.</p>
     *
     * @param queryRequest request body containing the search phrase and optional page number
     * @return API response containing the matching invoices
     */
    public Response searchInvoices(QueryRequest queryRequest) {
        return query(INVOICE_PATH + "/search", queryRequest);
    }


}
