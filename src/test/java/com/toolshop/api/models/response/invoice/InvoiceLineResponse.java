package com.toolshop.api.models.response.invoice;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.toolshop.api.models.response.product.ProductResponse;

import java.math.BigDecimal;

/**
 * One line of an invoice: a product, its quantity, and its prices.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InvoiceLineResponse {

    private String id;

    @JsonProperty("invoice_id")
    private String invoiceId;

    @JsonProperty("product_id")
    private String productId;

    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    @JsonProperty("discount_percentage")
    private BigDecimal discountPercentage;

    @JsonProperty("discounted_price")
    private BigDecimal discountedPrice;

    private Integer quantity;

    /** Product details embedded in the line. */
    private ProductResponse product;

    public InvoiceLineResponse(String id, String invoiceId, String productId, BigDecimal unitPrice,
                               BigDecimal discountPercentage, BigDecimal discountedPrice, Integer quantity,
                               ProductResponse product) {
        this.id = id;
        this.invoiceId = invoiceId;
        this.productId = productId;
        this.unitPrice = unitPrice;
        this.discountPercentage = discountPercentage;
        this.discountedPrice = discountedPrice;
        this.quantity = quantity;
        this.product = product;
    }

    public InvoiceLineResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public BigDecimal getDiscountPercentage() { return discountPercentage; }
    public void setDiscountPercentage(BigDecimal discountPercentage) { this.discountPercentage = discountPercentage; }

    public BigDecimal getDiscountedPrice() { return discountedPrice; }
    public void setDiscountedPrice(BigDecimal discountedPrice) { this.discountedPrice = discountedPrice; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public ProductResponse getProduct() { return product; }
    public void setProduct(ProductResponse product) { this.product = product; }
}
