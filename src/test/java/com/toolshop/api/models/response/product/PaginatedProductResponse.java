package com.toolshop.api.models.response.product;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaginatedProductResponse {
        @JsonProperty("current_page") int currentPage;
        @JsonProperty("data") List<ProductResponse> data;
        @JsonProperty("from") Integer from;
        @JsonProperty("last_page") int lastPage;
        @JsonProperty("per_page") int perPage;
        @JsonProperty("to") Integer to;
        @JsonProperty("total") int total;


    public PaginatedProductResponse(int currentPage, List<ProductResponse> data, Integer from, int lastPage, int perPage, Integer to, int total) {
        this.currentPage = currentPage;
        this.data = data;
        this.from = from;
        this.lastPage = lastPage;
        this.perPage = perPage;
        this.to = to;
        this.total = total;
    }

    public PaginatedProductResponse() {
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public List<ProductResponse> getData() {
        return data;
    }

    public Integer getFrom() {
        return from;
    }

    public int getLastPage() {
        return lastPage;
    }

    public int getPerPage() {
        return perPage;
    }

    public Integer getTo() {
        return to;
    }

    public int getTotal() {
        return total;
    }
}