package com.example.btgsap.domain.model.outbox;

import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.Delivery;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "delivery_outbox")
public class DeliveryOutbox {
    @Id
    private Long id;
    private String orderId;
    private DeliveryStatus status;
    private String details;

    public DeliveryOutbox fromDelivery(Delivery delivery) {
        DeliveryOutbox outbox = new DeliveryOutbox();
        outbox.setId(delivery.getId());
        outbox.setOrderId(delivery.getOrderId());
        outbox.setStatus(DeliveryStatus.valueOf(delivery.getStatus()));
        outbox.setDetails(delivery.getDetails());
        return outbox;
    }
}
