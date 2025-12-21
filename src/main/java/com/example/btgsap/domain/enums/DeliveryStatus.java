package com.example.btgsap.domain.enums;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public enum DeliveryStatus {
    CREATED,
    IN_TRANSIT,
    DELIVERED;

    public boolean canTransitionTo(DeliveryStatus target) {
        if (target == null) return false;
        switch (this) {
            case CREATED:
                return target == IN_TRANSIT || target == DELIVERED;
            case IN_TRANSIT:
                return target == DELIVERED;
            case DELIVERED:
                return false;
            default:
                return false;
        }
    }

    public void assertCanTransitionTo(DeliveryStatus target) {
        if (!canTransitionTo(target)) {
            throw new IllegalStateException("Transição inválida: " + this + " -> " + target);
        }
    }

    public Set<DeliveryStatus> nextAllowed() {
        switch (this) {
            case CREATED:
                return EnumSet.of(IN_TRANSIT, DELIVERED);
            case IN_TRANSIT:
                return EnumSet.of(DELIVERED);
            case DELIVERED:
                return Collections.emptySet();
            default:
                return Collections.emptySet();
        }
    }
}
