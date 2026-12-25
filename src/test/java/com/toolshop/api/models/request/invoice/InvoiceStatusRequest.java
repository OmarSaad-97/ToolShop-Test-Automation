package com.toolshop.api.models.request.invoice;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.toolshop.utilities.enums.InvoiceStatus;
import jakarta.validation.constraints.Size;

/**
 * Request body for {@code PUT /invoices/{invoiceId}/status}.
 *
 * <p>{@code status} selects the new invoice state. {@code status_message} is optional and,
 * when present, must be between 5 and 50 characters. The spec allows it to be {@code null}.</p>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InvoiceStatusRequest {

    private InvoiceStatus status;

    @Size(min = 5, max = 50)
    @JsonProperty("status_message")
    private String statusMessage;

    public InvoiceStatusRequest() {
    }

    public InvoiceStatusRequest(InvoiceStatus status, String statusMessage) {
        this.status = status;
        this.statusMessage = statusMessage;
    }

    public InvoiceStatus getStatus() { return status; }
    public void setStatus(InvoiceStatus status) { this.status = status; }

    public String getStatusMessage() { return statusMessage; }
    public void setStatusMessage(String statusMessage) { this.statusMessage = statusMessage; }
}