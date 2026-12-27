package com.toolshop.api.models.response.cart;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CartResponse {
        @JsonProperty("id") private String id;
        @JsonProperty("additional_discount_percentage") private Double additionalDiscountPercentage;
        @JsonProperty("lat") private Double lat;
        @JsonProperty("lng") private Double lng;
        @JsonProperty("cart_items") private List<CartItem> cartItems;

    public CartResponse(String id, Double additionalDiscountPercentage, Double lat, Double lng, List<CartItem> cartItems) {
        this.id = id;
        this.additionalDiscountPercentage = additionalDiscountPercentage;
        this.lat = lat;
        this.lng = lng;
        this.cartItems = cartItems;
    }

    public CartResponse() {
    }

    public String getId() {
        return id;
    }

    public Double getAdditionalDiscountPercentage() {
        return additionalDiscountPercentage;
    }

    public Double getLat() {
        return lat;
    }

    public Double getLng() {
        return lng;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }
}
