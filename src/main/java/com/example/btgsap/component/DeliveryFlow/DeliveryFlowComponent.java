package com.example.btgsap.component.DeliveryFlow;

import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.dto.HistoryDTO;
import com.example.btgsap.domain.model.Delivery;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface DeliveryFlowComponent {
    DeliveryDTO createDeliveryFlow(String order);
    DeliveryDTO getDeliveryOrder(String orderId);
    List<HistoryDTO> getHistoryById(String orderId);
}
