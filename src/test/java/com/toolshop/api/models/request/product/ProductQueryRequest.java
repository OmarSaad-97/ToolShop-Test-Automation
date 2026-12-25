package com.toolshop.api.models.request.product;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request body for the HTTP QUERY variant of {@code GET /products}.
 *
 * <p>Each field corresponds to a query parameter of {@code GET /products}.
 * Fields left {@code null} are omitted from the JSON body, so only the
 * filters you set are sent.</p>
 *
 * <p>All values are strings, matching the Swagger definition, including {@code page}.</p>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductQueryRequest {

    @JsonProperty("by_brand")
    private String byBrand;

    @JsonProperty("by_category")
    private String byCategory;

    @JsonProperty("is_rental")
    private String isRental;

    /** Price range, for example {@code price,10,30}. */
    private String between;

    /** Sort expression, for example {@code price,asc}. */
    private String sort;

    /** Page number, sent as a string. */
    private String page;

    public ProductQueryRequest() {
    }

    public ProductQueryRequest(String byBrand, String byCategory, String isRental, String between, String sort, String page) {
        this.byBrand = byBrand;
        this.byCategory = byCategory;
        this.isRental = isRental;
        this.between = between;
        this.sort = sort;
        this.page = page;
    }

    public String getByBrand() { return byBrand; }
    public void setByBrand(String byBrand) { this.byBrand = byBrand; }

    public String getByCategory() { return byCategory; }
    public void setByCategory(String byCategory) { this.byCategory = byCategory; }

    public String getIsRental() { return isRental; }
    public void setIsRental(String isRental) { this.isRental = isRental; }

    public String getBetween() { return between; }
    public void setBetween(String between) { this.between = between; }

    public String getSort() { return sort; }
    public void setSort(String sort) { this.sort = sort; }

    public String getPage() { return page; }
    public void setPage(String page) { this.page = page; }
}
