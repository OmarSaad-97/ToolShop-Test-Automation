package com.toolshop.api.models.response.productspec;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * One specification of a product, grouped by name, with all of its values.
 *
 * <p>Returned as a list by the endpoint that retrieves all product specifications.
 * Each item holds one spec name and every value recorded for it.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductSpecSummary {

    private String name;
    private List<String> values;
    private String unit;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<String> getValues() { return values; }
    public void setValues(List<String> values) { this.values = values; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
}
