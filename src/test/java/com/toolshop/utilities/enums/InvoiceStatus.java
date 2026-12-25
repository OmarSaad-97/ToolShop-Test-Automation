package com.toolshop.utilities.enums;

/**
 * Status values accepted by {@code PUT /invoices/{invoiceId}/status}.
 *
 * <p>Each constant name matches the JSON value exactly, so no custom serialization is needed.</p>
 */
public enum InvoiceStatus {
    AWAITING_FULFILLMENT,
    ON_HOLD,
    AWAITING_SHIPMENT,
    SHIPPED,
    COMPLETED
}
