package com.toolshop.api.models.response.cart;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CartItem {
    @JsonProperty("id")
    String id;
    @JsonProperty("quantity")
    int quantity;
    @JsonProperty("discount_percentage")
    Double discountPercentage;
    @JsonProperty("cart_id")
    String cartId;
    @JsonProperty("product_id")
    String productId;
    @JsonProperty("product")
    Product product;

    public CartItem(String id, int quantity, Double discountPercentage, String cartId, String productId, Product product) {
        this.id = id;
        this.quantity = quantity;
        this.discountPercentage = discountPercentage;
        this.cartId = cartId;
        this.productId = productId;
        this.product = product;
    }

    public CartItem() {
    }

    public String getId() {
        return id;
    }

    public int getQuantity() {
        return quantity;
    }

    public Double getDiscountPercentage() {
        return discountPercentage;
    }

    public String getCartId() {
        return cartId;
    }

    public String getProductId() {
        return productId;
    }

    public Product getProduct() {
        return product;
    }
}