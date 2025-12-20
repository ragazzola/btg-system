package com.example.btgsap.parser;

import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;

public final class DeliveryOutboxParser {

    private DeliveryOutboxParser() {}

    public static DeliveryOutbox fromString(String s) {
        if (s == null) return null;
        String in = s.trim();
        String prefix = "DeliveryOutbox(";
        if (in.startsWith(prefix) && in.endsWith(")")) {
            in = in.substring(prefix.length(), in.length() - 1);
        }

        DeliveryOutbox out = new DeliveryOutbox();

        if (in.isEmpty()) return out;

        String[] tokens = in.split(", ");
        for (String token : tokens) {
            int eq = token.indexOf('=');
            if (eq <= 0) continue;
            String key = token.substring(0, eq).trim();
            String val = token.substring(eq + 1).trim();

            switch (key) {
                case "id":
                    try {
                        out.setId(Long.parseLong(val));
                    } catch (NumberFormatException ignored) {
                    }
                    break;
                case "orderId":
                    out.setOrderId(val);
                    break;
                case "status":
                    out.setStatus(DeliveryStatus.valueOf(val));
                    break;
                case "details":
                    out.setDetails(val);
                    break;
                default:
                    // campos inesperados podem ser ignorados ou guardados se houver mapa
                    break;
            }
        }
        return out;
    }
}
