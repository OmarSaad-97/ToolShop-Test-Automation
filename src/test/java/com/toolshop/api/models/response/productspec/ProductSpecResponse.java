package com.toolshop.api.models.response.productspec;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductSpecResponse {

    private String id;

    @JsonProperty("product_id")
    private String productId;

    @JsonProperty("spec_name")
    private String specName;

    @JsonProperty("spec_value")
    private String specValue;

    @JsonProperty("spec_unit")
    private String specUnit;

    public ProductSpecResponse(String id, String productId, String specName, String specValue, String specUnit) {
        this.id = id;
        this.productId = productId;
        this.specName = specName;
        this.specValue = specValue;
        this.specUnit = specUnit;
    }

    public ProductSpecResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getSpecName() { return specName; }
    public void setSpecName(String specName) { this.specName = specName; }

    public String getSpecValue() { return specValue; }
    public void setSpecValue(String specValue) { this.specValue = specValue; }

    public String getSpecUnit() { return specUnit; }
    public void setSpecUnit(String specUnit) { this.specUnit = specUnit; }
}
