package com.toolshop.api.models.response.report;

public class TotalSalesResponse {

    private int year;
    private int total;

    public TotalSalesResponse(int year, int total) {
        this.year = year;
        this.total = total;
    }

    public int getYear() {
        return year;
    }

    public int getTotal() {
        return total;
    }

    public TotalSalesResponse() {
    }
}
