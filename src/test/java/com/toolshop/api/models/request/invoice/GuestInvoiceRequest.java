package com.toolshop.api.models.request.invoice;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.toolshop.api.models.request.payment.PaymentDetails;
import com.toolshop.utilities.enums.PaymentMethod;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request body for {@code POST /invoices/guest}.
 *
 * <p>Used for checkout without an account. The billing fields, {@code payment_method},
 * {@code cart_id}, and {@code payment_details} are required. The guest fields
 * ({@code guest_email}, {@code guest_first_name}, {@code guest_last_name}) are optional.</p>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GuestInvoiceRequest {

    @NotBlank
    @JsonProperty("billing_street")
    private String billingStreet;

    @NotBlank
    @JsonProperty("billing_city")
    private String billingCity;

    @NotBlank
    @JsonProperty("billing_state")
    private String billingState;

    @NotBlank
    @JsonProperty("billing_country")
    private String billingCountry;

    @NotBlank
    @JsonProperty("billing_postal_code")
    private String billingPostalCode;

    @NotNull
    @JsonProperty("payment_method")
    private PaymentMethod paymentMethod;

    @NotBlank
    @JsonProperty("cart_id")
    private String cartId;

    @NotNull
    @JsonProperty("payment_details")
    private PaymentDetails paymentDetails;

    @Email
    @JsonProperty("guest_email")
    private String guestEmail;

    @JsonProperty("guest_first_name")
    private String guestFirstName;

    @JsonProperty("guest_last_name")
    private String guestLastName;

    private GuestInvoiceRequest() {
    }

    private GuestInvoiceRequest(String billingStreet, String billingCity, String billingState, String billingCountry,
                               String billingPostalCode, PaymentMethod paymentMethod, String cartId,
                               PaymentDetails paymentDetails, String guestEmail, String guestFirstName, String guestLastName) {
        this.billingStreet = billingStreet;
        this.billingCity = billingCity;
        this.billingState = billingState;
        this.billingCountry = billingCountry;
        this.billingPostalCode = billingPostalCode;
        this.paymentMethod = paymentMethod;
        this.cartId = cartId;
        this.paymentDetails = paymentDetails;
        this.guestEmail = guestEmail;
        this.guestFirstName = guestFirstName;
        this.guestLastName = guestLastName;
    }

    public String getBillingStreet() { return billingStreet; }
    public void setBillingStreet(String billingStreet) { this.billingStreet = billingStreet; }

    public String getBillingCity() { return billingCity; }
    public void setBillingCity(String billingCity) { this.billingCity = billingCity; }

    public String getBillingState() { return billingState; }
    public void setBillingState(String billingState) { this.billingState = billingState; }

    public String getBillingCountry() { return billingCountry; }
    public void setBillingCountry(String billingCountry) { this.billingCountry = billingCountry; }

    public String getBillingPostalCode() { return billingPostalCode; }
    public void setBillingPostalCode(String billingPostalCode) { this.billingPostalCode = billingPostalCode; }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getCartId() { return cartId; }
    public void setCartId(String cartId) { this.cartId = cartId; }

    public PaymentDetails getPaymentDetails() { return paymentDetails; }
    public void setPaymentDetails(PaymentDetails paymentDetails) { this.paymentDetails = paymentDetails; }

    public String getGuestEmail() { return guestEmail; }
    public void setGuestEmail(String guestEmail) { this.guestEmail = guestEmail; }

    public String getGuestFirstName() { return guestFirstName; }
    public void setGuestFirstName(String guestFirstName) { this.guestFirstName = guestFirstName; }

    public String getGuestLastName() { return guestLastName; }
    public void setGuestLastName(String guestLastName) { this.guestLastName = guestLastName; }



    public static class Builder {
        @NotBlank
        @JsonProperty("billing_street")
        private String billingStreet;

        @NotBlank
        @JsonProperty("billing_city")
        private String billingCity;

        @NotBlank
        @JsonProperty("billing_state")
        private String billingState;

        @NotBlank
        @JsonProperty("billing_country")
        private String billingCountry;

        @NotBlank
        @JsonProperty("billing_postal_code")
        private String billingPostalCode;

        @NotNull
        @JsonProperty("payment_method")
        private PaymentMethod paymentMethod;

        @NotBlank
        @JsonProperty("cart_id")
        private String cartId;

        @NotNull
        @JsonProperty("payment_details")
        private PaymentDetails paymentDetails;

        @Email
        @JsonProperty("guest_email")
        private String guestEmail;

        @JsonProperty("guest_first_name")
        private String guestFirstName;

        @JsonProperty("guest_last_name")
        private String guestLastName;

        public Builder setBillingStreet(String billingStreet) {
            this.billingStreet = billingStreet;
            return this;
        }

        public Builder setBillingCity(String billingCity) {
            this.billingCity = billingCity;return this;
        }

        public Builder setBillingState(String billingState) {
            this.billingState = billingState;return this;
        }

        public Builder setBillingCountry(String billingCountry) {
            this.billingCountry = billingCountry;return this;
        }

        public Builder setBillingPostalCode(String billingPostalCode) {
            this.billingPostalCode = billingPostalCode;return this;
        }

        public Builder setPaymentMethod(PaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;return this;
        }

        public Builder setCartId(String cartId) {
            this.cartId = cartId;return this;
        }

        public Builder setPaymentDetails(PaymentDetails paymentDetails) {
            this.paymentDetails = paymentDetails;return this;
        }

        public Builder setGuestEmail(String guestEmail) {
            this.guestEmail = guestEmail;return this;
        }

        public Builder setGuestFirstName(String guestFirstName) {
            this.guestFirstName = guestFirstName;return this;
        }

        public Builder setGuestLastName(String guestLastName) {
            this.guestLastName = guestLastName;return this;
        }

        public GuestInvoiceRequest build() {
            return new GuestInvoiceRequest(billingStreet, billingCity, billingState, billingCountry,
                     billingPostalCode,  paymentMethod, cartId,
                     paymentDetails,  guestEmail, guestFirstName, guestLastName);
        }

    }

}
