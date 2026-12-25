package com.toolshop.api.models.request.payment;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BuyNowPayLaterDetails implements PaymentDetails {

    @JsonProperty("monthly_installments")
    private String monthlyInstallments;

    public BuyNowPayLaterDetails() {
    }

    public BuyNowPayLaterDetails(String monthlyInstallments) {
        this.monthlyInstallments = monthlyInstallments;
    }

    public String getMonthlyInstallments() { return monthlyInstallments; }
    public void setMonthlyInstallments(String monthlyInstallments) { this.monthlyInstallments = monthlyInstallments; }
}
