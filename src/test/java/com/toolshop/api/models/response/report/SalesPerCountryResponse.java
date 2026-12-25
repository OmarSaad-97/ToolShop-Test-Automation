package com.toolshop.api.models.response.report;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SalesPerCountryResponse {

    @JsonProperty("billing_country")
    private String billingCountry ;

    @JsonProperty("total_sales")
    private String totalSales ;

    public SalesPerCountryResponse(String billingCountry, String totalSales) {
        this.billingCountry = billingCountry;
        this.totalSales = totalSales;
    }

    public SalesPerCountryResponse() {
    }

    public String getBillingCountry() {
        return billingCountry;
    }

    public String getTotalSales() {
        return totalSales;
    }

}

