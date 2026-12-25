package com.toolshop.api.models.request.payment;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreditCardDetails implements PaymentDetails {

    @JsonProperty("credit_card_number")
    private String creditCardNumber;

    @JsonProperty("expiration_date")
    private String expirationDate;

    private String cvv;

    @JsonProperty("card_holder_name")
    private String cardHolderName;

    public CreditCardDetails() {
    }

    public CreditCardDetails(String creditCardNumber, String expirationDate, String cvv, String cardHolderName) {
        this.creditCardNumber = creditCardNumber;
        this.expirationDate = expirationDate;
        this.cvv = cvv;
        this.cardHolderName = cardHolderName;
    }

    public String getCreditCardNumber() { return creditCardNumber; }
    public void setCreditCardNumber(String creditCardNumber) { this.creditCardNumber = creditCardNumber; }

    public String getExpirationDate() { return expirationDate; }
    public void setExpirationDate(String expirationDate) { this.expirationDate = expirationDate; }

    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }

    public String getCardHolderName() { return cardHolderName; }
    public void setCardHolderName(String cardHolderName) { this.cardHolderName = cardHolderName; }
}
