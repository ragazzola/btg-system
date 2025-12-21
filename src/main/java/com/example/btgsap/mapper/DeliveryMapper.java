package com.example.btgsap.mapper;

import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.domain.model.HistoryOrder;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class DeliveryMapper {
    public DeliveryDTO toDeliveryDto(Delivery delivery) {
        if (delivery == null) {
            return null;
        }

        return DeliveryDTO.builder()
                .details(delivery.getDetails())
                .orderId(delivery.getOrderId())
                .status(DeliveryStatus.valueOf(delivery.getStatus()))
                .build();
    }
}
