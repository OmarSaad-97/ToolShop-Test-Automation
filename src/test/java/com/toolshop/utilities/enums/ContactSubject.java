package com.toolshop.utilities.enums;

import java.util.Arrays;

public enum ContactSubject {

        CUSTOMER_SERVICE("customer-service", "Customer service"),
        WEBMASTER("webmaster", "Webmaster"),
        RETURN("return", "Return"),
        PAYMENTS("payments", "Payments"),
        WARRANTY("warranty", "Warranty"),
        STATUS_OF_ORDER("status-of-order", "Status of my order");

        private final String value;
        private final String displayText;

        ContactSubject(String value, String displayText) {
            this.value = value;
            this.displayText = displayText;
        }

        public String getValue() {
            return value;
        }

        public String getDisplayText() {
            return displayText;
        }

        /**
         * Finds a subject by its option value ("payments") or display text ("Payments"),
         * ignoring case and surrounding spaces.
         */
        public static ContactSubject fromString(String input) {
            if (input == null) {
                throw new IllegalArgumentException("Contact subject must not be null");
            }
            String trimmed = input.trim();
            return Arrays.stream(values())
                    .filter(s -> s.value.equalsIgnoreCase(trimmed)
                            || s.displayText.equalsIgnoreCase(trimmed))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Unknown contact subject: " + input));
        }
}

