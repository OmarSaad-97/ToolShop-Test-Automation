package com.toolshop.api.models.response.report;

public class BestSellingCategoriesResponse {

     private String category_name;
     private String total_earned;

    public BestSellingCategoriesResponse(String category_name, String total_earned) {
        this.category_name = category_name;
        this.total_earned = total_earned;
    }

    public BestSellingCategoriesResponse() {
    }

    public String getCategory_name() {
        return category_name;
    }

    public String getTotal_earned() {
        return total_earned;
    }
}
