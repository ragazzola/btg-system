package com.example.btgsap.mapper;

import com.example.btgsap.domain.dto.HistoryDTO;
import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.domain.model.HistoryOrder;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class HistoryMapper {

    public HistoryOrder toHistoryOrder(DeliveryOutbox delivery) {
        if (delivery == null) {
            return null;
        }

        String updatedAt = OffsetDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME);

        return HistoryOrder.builder()
                .orderId(delivery.getOrderId())
                .status(String.valueOf(delivery.getStatus()))
                .updateAt(updatedAt)
                .build();
    }

    public HistoryDTO toHistoryDto(HistoryOrder historyOrder) {
        if (historyOrder == null) {
            return null;
        }

        return HistoryDTO.builder()
                .orderId(historyOrder.getOrderId())
                .status(historyOrder.getStatus())
                .updateAt(historyOrder.getUpdateAt())
                .build();
    }
}


