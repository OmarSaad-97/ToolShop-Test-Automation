package com.toolshop.api.models.response.report;

public class ProductCountResponse {

    private String name;
    private String count;

    public ProductCountResponse(String name, String count) {
        this.name = name;
        this.count = count;
    }

    public ProductCountResponse() {
    }

    public String getName() {
        return name;
    }

    public String getCount() {
        return count;
    }
}
