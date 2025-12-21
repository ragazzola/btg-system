package com.example.btgsap.util;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public final class UuidUtil {

    private UuidUtil() { }

    public static String newOrderUuid(String namespace, String name) {
        String combined = (namespace == null ? "" : namespace) + ":" + (name == null ? "" : name);
        return (combined+"-"+UUID.randomUUID());
    }
}
