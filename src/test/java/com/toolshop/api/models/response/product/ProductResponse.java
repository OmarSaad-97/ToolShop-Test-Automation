package com.toolshop.api.models.response.product;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.toolshop.api.models.response.BrandResponse;
import com.toolshop.api.models.response.category.CategoryResponse;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductResponse {

    private String id;
    private String name;
    private String description;
    private BigDecimal price;

    @JsonProperty("is_location_offer")
    private boolean locationOffer;

    @JsonProperty("is_rental")
    private boolean rental;

    @JsonProperty("in_stock")
    private boolean inStock;

    @JsonProperty("co2_rating")
    private String co2Rating;

    @JsonProperty("is_eco_friendly")
    private boolean ecoFriendly;

    private BrandResponse brand;
    private CategoryResponse category;

    @JsonProperty("product_image")
    private ImageResponse productImage;

    public ProductResponse(String id, String name, String description, BigDecimal price, boolean locationOffer,
                           boolean rental, boolean inStock, String co2Rating, boolean ecoFriendly, BrandResponse brand,
                           CategoryResponse category, ImageResponse productImage) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.locationOffer = locationOffer;
        this.rental = rental;
        this.inStock = inStock;
        this.co2Rating = co2Rating;
        this.ecoFriendly = ecoFriendly;
        this.brand = brand;
        this.category = category;
        this.productImage = productImage;
    }

    public ProductResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public boolean isLocationOffer() { return locationOffer; }
    public void setLocationOffer(boolean locationOffer) { this.locationOffer = locationOffer; }

    public boolean isRental() { return rental; }
    public void setRental(boolean rental) { this.rental = rental; }

    public boolean isInStock() { return inStock; }
    public void setInStock(boolean inStock) { this.inStock = inStock; }

    public String getCo2Rating() { return co2Rating; }
    public void setCo2Rating(String co2Rating) { this.co2Rating = co2Rating; }

    public boolean isEcoFriendly() { return ecoFriendly; }
    public void setEcoFriendly(boolean ecoFriendly) { this.ecoFriendly = ecoFriendly; }

    public BrandResponse getBrand() { return brand; }
    public void setBrand(BrandResponse brand) { this.brand = brand; }

    public CategoryResponse getCategory() { return category; }
    public void setCategory(CategoryResponse category) { this.category = category; }

    public ImageResponse getProductImage() { return productImage; }
    public void setProductImage(ImageResponse productImage) { this.productImage = productImage; }
}
