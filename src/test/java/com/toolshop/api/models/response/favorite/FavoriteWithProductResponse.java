package com.toolshop.api.models.response.favorite;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.toolshop.api.models.response.product.ProductResponse;

/**
 * A favorite with the full product embedded, as returned by {@code GET /favorites}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FavoriteWithProductResponse extends FavoriteResponse {

    private ProductResponse product;

    public FavoriteWithProductResponse(String id, String productId, String userId, ProductResponse product) {
        super(id, productId, userId);
        this.product = product;
    }

    public FavoriteWithProductResponse(ProductResponse product) {
        this.product = product;
    }

    public ProductResponse getProduct() { return product; }
    public void setProduct(ProductResponse product) { this.product = product; }
}
