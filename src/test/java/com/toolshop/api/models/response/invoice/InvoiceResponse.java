package com.toolshop.api.models.response.invoice;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * Invoice returned by the invoice endpoints.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InvoiceResponse {

    private String id;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("invoice_date")
    private String invoiceDate;

    @JsonProperty("invoice_number")
    private String invoiceNumber;

    @JsonProperty("billing_street")
    private String billingStreet;

    @JsonProperty("billing_city")
    private String billingCity;

    @JsonProperty("billing_country")
    private String billingCountry;

    @JsonProperty("billing_state")
    private String billingState;

    @JsonProperty("billing_postal_code")
    private String billingPostalCode;

    @JsonProperty("additional_discount_percentage")
    private BigDecimal additionalDiscountPercentage;

    @JsonProperty("additional_discount_amount")
    private BigDecimal additionalDiscountAmount;

    private BigDecimal subtotal;
    private BigDecimal total;

    private String status;

    @JsonProperty("status_message")
    private String statusMessage;

    /** The spec names this field {@code invoicelines} in lowercase. */
    @JsonProperty("invoicelines")
    private List<InvoiceLineResponse> invoiceLines;

    @JsonProperty("created_at")
    private String createdAt;

    public InvoiceResponse(String id, String userId, String invoiceDate, String invoiceNumber, String billingStreet,
                           String billingCity, String billingCountry, String billingState, String billingPostalCode,
                           BigDecimal additionalDiscountPercentage, BigDecimal additionalDiscountAmount,
                           BigDecimal subtotal, BigDecimal total, String status, String statusMessage,
                           List<InvoiceLineResponse> invoiceLines, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.invoiceDate = invoiceDate;
        this.invoiceNumber = invoiceNumber;
        this.billingStreet = billingStreet;
        this.billingCity = billingCity;
        this.billingCountry = billingCountry;
        this.billingState = billingState;
        this.billingPostalCode = billingPostalCode;
        this.additionalDiscountPercentage = additionalDiscountPercentage;
        this.additionalDiscountAmount = additionalDiscountAmount;
        this.subtotal = subtotal;
        this.total = total;
        this.status = status;
        this.statusMessage = statusMessage;
        this.invoiceLines = invoiceLines;
        this.createdAt = createdAt;
    }

    public InvoiceResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(String invoiceDate) { this.invoiceDate = invoiceDate; }

    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public String getBillingStreet() { return billingStreet; }
    public void setBillingStreet(String billingStreet) { this.billingStreet = billingStreet; }

    public String getBillingCity() { return billingCity; }
    public void setBillingCity(String billingCity) { this.billingCity = billingCity; }

    public String getBillingCountry() { return billingCountry; }
    public void setBillingCountry(String billingCountry) { this.billingCountry = billingCountry; }

    public String getBillingState() { return billingState; }
    public void setBillingState(String billingState) { this.billingState = billingState; }

    public String getBillingPostalCode() { return billingPostalCode; }
    public void setBillingPostalCode(String billingPostalCode) { this.billingPostalCode = billingPostalCode; }

    public BigDecimal getAdditionalDiscountPercentage() { return additionalDiscountPercentage; }
    public void setAdditionalDiscountPercentage(BigDecimal v) { this.additionalDiscountPercentage = v; }

    public BigDecimal getAdditionalDiscountAmount() { return additionalDiscountAmount; }
    public void setAdditionalDiscountAmount(BigDecimal v) { this.additionalDiscountAmount = v; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getStatusMessage() { return statusMessage; }
    public void setStatusMessage(String statusMessage) { this.statusMessage = statusMessage; }

    public List<InvoiceLineResponse> getInvoiceLines() { return invoiceLines; }
    public void setInvoiceLines(List<InvoiceLineResponse> invoiceLines) { this.invoiceLines = invoiceLines; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}