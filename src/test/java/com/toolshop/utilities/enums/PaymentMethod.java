package com.toolshop.utilities.enums;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Payment methods accepted by {@code POST /payment/check}.
 *
 * <p>Each constant holds the exact string the API expects, so the
 * enum name can use Java naming while the JSON value stays unchanged.</p>
 */
public enum PaymentMethod {
    BANK_TRANSFER("bank-transfer"),
    CASH_ON_DELIVERY("cash-on-delivery"),
    CREDIT_CARD("credit-card"),
    BUY_NOW_PAY_LATER("buy-now-pay-later"),
    GIFT_CARD("gift-card");

    private final String value;

    PaymentMethod(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}