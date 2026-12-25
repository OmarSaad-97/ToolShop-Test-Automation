package com.toolshop.api.models.response.report;

public class AverageSalesWeekResponse {

    private int week;
    private int average;
    private int amount;

    public AverageSalesWeekResponse(int week, int average, int amount) {
        this.week = week;
        this.average = average;
        this.amount = amount;
    }

    public AverageSalesWeekResponse() {
    }

    public int getWeek() {
        return week;
    }

    public int getAverage() {
        return average;
    }

    public int getAmount() {
        return amount;
    }
}
