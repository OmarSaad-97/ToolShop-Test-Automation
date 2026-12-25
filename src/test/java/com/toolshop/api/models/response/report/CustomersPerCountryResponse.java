package com.toolshop.api.models.response.report;

public class CustomersPerCountryResponse {

    private int amount;
    private String country;

    public CustomersPerCountryResponse(int amount, String country) {
        this.amount = amount;
        this.country = country;
    }

    public CustomersPerCountryResponse() {
    }

    public int getAmount() {
        return amount;
    }

    public String getCountry() {
        return country;
    }
}
