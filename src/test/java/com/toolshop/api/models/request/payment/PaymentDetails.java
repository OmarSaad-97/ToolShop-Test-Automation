package com.toolshop.api.models.request.payment;

/**
 * Marker interface for the {@code payment_details} object.
 *
 * <p>The API accepts one of several detail shapes, depending on the payment method.
 * Each shape implements this interface, so {@link PaymentRequest} can hold any of them.</p>
 */
public interface PaymentDetails {
}
