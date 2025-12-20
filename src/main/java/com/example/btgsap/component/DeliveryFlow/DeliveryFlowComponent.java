package com.example.btgsap.component.DeliveryFlow;

import com.example.btgsap.domain.model.Delivery;
import org.springframework.stereotype.Component;

@Component
public interface DeliveryFlowComponent {
    Delivery createDeliveryFlow(String order);
    void updateDeliveryFlow(String order);
    Delivery getDeliveryOrder(String orderId);
}
