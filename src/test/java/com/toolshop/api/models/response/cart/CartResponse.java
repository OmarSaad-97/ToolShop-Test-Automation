package com.toolshop.api.models.response.cart;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CartResponse {

    private String id;

    public CartResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
