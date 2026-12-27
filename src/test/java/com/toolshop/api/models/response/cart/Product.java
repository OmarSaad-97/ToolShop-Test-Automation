package com.toolshop.api.models.response.cart;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Product(
        @JsonProperty("id") String id,
        @JsonProperty("name") String name,
        @JsonProperty("description") String description,
        @JsonProperty("price") double price,
        @JsonProperty("is_location_offer") boolean isLocationOffer,
        @JsonProperty("is_rental") boolean isRental,
        @JsonProperty("co2_rating") String co2Rating,
        @JsonProperty("in_stock") boolean inStock,
        @JsonProperty("is_eco_friendly") boolean isEcoFriendly
) {}