package com.example.btgsap.component.DeliveryFlow;

import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.model.Delivery;
import org.springframework.stereotype.Component;

@Component
public interface DeliveryFlowComponent {
    DeliveryDTO createDeliveryFlow(String order);
    void updateDeliveryFlow(String order);
    DeliveryDTO getDeliveryOrder(String orderId);
}
