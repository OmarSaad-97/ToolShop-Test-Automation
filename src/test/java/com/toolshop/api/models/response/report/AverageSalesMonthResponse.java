package com.toolshop.api.models.response.report;

public class AverageSalesMonthResponse {
    private int month;
    private int average;
    private int amount;

    public AverageSalesMonthResponse() {
    }

    public AverageSalesMonthResponse(int month, int average, int amount) {
        this.month = month;
        this.average = average;
        this.amount = amount;
    }

    public int getMonth() {
        return month;
    }

    public int getAverage() {
        return average;
    }

    public int getAmount() {
        return amount;
    }
}
