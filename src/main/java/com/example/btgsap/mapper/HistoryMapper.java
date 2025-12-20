package com.example.btgsap.mapper;

import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.domain.model.HistoryOrder;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

import static com.example.btgsap.domain.enums.DeliveryStatus.*;

@Component
public class HistoryMapper {

    public HistoryOrder toHistoryOrder(DeliveryOutbox delivery) {
        if (delivery == null) {
            return null;
        }

        //DeliveryStatus status = delivery.getStatus();
        String status;
        if (delivery.getStatus() == null) {
            status = "-";
        } else {
            switch (delivery.getStatus()) {
                case CREATED:
                    status = "Pedido Criado";
                    break;
                case IN_TRANSIT:
                    status = "Pedido em Trânsito";
                    break;
                case DELIVERED:
                    status = "Pedido Entregue";
                    break;
                case CANCELLED:
                    status = "Pedido Cancelado";
                    break;
                default:
                    status = delivery.getStatus().toString(); // fallback
            }
        }

        String updatedAt = OffsetDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

        return HistoryOrder.builder()
                .orderId(delivery.getOrderId())
                .userStatus(status)
                .updateAt(updatedAt)
                .build();
    }
}
