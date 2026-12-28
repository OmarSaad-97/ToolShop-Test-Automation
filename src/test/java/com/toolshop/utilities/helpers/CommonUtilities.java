package com.toolshop.utilities.helpers;

import java.util.Map;

public final class CommonUtilities {

    public static void putIfPresent(Map<String, Object> params, String key, Object value) {
        if (value == null) {
            return;
        }
        if (value instanceof String && ((String) value).isBlank()) {
            return;
        }
        params.put(key, value);
    }

}
