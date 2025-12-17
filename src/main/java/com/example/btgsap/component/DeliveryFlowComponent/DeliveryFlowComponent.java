package com.example.btgsap.component.DeliveryFlowComponent;

import org.springframework.stereotype.Component;

@Component
public interface DeliveryFlowComponent {
    String createDeliveryFlow(String order);
    Void updateDeliveryFlow(String order);
    String getAllDeliveryFlows();
}
