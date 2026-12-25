package com.toolshop.api.models.request;

public class QueryRequest {
    private String q;
    private int page;

    public QueryRequest(String q, int page) {
        this.q = q;
        this.page = page;
    }

    public QueryRequest() {
    }

    public String getQ() {
        return q;
    }

    public void setQ(String q) {
        this.q = q;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    @Override
    public String toString() {
        return "QueryRequest{" +
                "q='" + q + '\'' +
                ", page=" + page +
                '}';
    }
}
