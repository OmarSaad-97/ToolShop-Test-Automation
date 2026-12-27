package com.toolshop.api.models.response.cart;

public class NewCartResponse{
    private String id;

    public NewCartResponse(String id) {
        this.id = id;
    }

    public NewCartResponse() {

    }

    public String getId() {
        return id;
    }
}
