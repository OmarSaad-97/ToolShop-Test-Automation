package com.toolshop.api.models.request.product;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductRequest {

    private String name;
    private String description;
    private BigDecimal price;

    @JsonProperty("category_id")
    private String categoryId;

    @JsonProperty("brand_id")
    private String brandId;

    @JsonProperty("product_image_id")
    private String productImageId;

    // Boxed Boolean so an unset flag is omitted from the request instead of sent as false
    @JsonProperty("is_location_offer")
    private Boolean locationOffer;

    @JsonProperty("is_rental")
    private Boolean rental;

    @JsonProperty("co2_rating")
    private String co2Rating;

    public ProductRequest(String name, String description, BigDecimal price, String categoryId,
                          String brandId, String productImageId, Boolean locationOffer, Boolean rental, String co2Rating) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.productImageId = productImageId;
        this.locationOffer = locationOffer;
        this.rental = rental;
        this.co2Rating = co2Rating;
    }

    public ProductRequest() {
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getCategoryId() { return categoryId; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }

    public String getBrandId() { return brandId; }
    public void setBrandId(String brandId) { this.brandId = brandId; }

    public String getProductImageId() { return productImageId; }
    public void setProductImageId(String productImageId) { this.productImageId = productImageId; }

    public Boolean getLocationOffer() { return locationOffer; }
    public void setLocationOffer(Boolean locationOffer) { this.locationOffer = locationOffer; }

    public Boolean getRental() { return rental; }
    public void setRental(Boolean rental) { this.rental = rental; }

    public String getCo2Rating() { return co2Rating; }
    public void setCo2Rating(String co2Rating) { this.co2Rating = co2Rating; }
}
