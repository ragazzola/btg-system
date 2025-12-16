package com.example.btgsap.component.DeliveryFlowComponent.impl;

import com.example.btgsap.component.DeliveryFlowComponent.DeliveryFlowComponent;
import com.example.btgsap.service.DeliveryFlowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DeliveryFlowComponentImpl implements DeliveryFlowComponent {

    @Autowired
    DeliveryFlowService deliveryFlowService;

    @Override
    public String createDeliveryFlow(String order) {
        String processedOrder = deliveryFlowService.createOrder(order);
        return processedOrder;
    }
}
