package com.example.btgsap.service.impl;

import com.example.btgsap.component.DeliveryFlowComponent.DeliveryFlowComponent;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.repository.DeliveryRepository;
import com.example.btgsap.service.DeliveryFlowService;
import org.springframework.stereotype.Service;

@Service
public class DeliveryFlowServiceImpl implements DeliveryFlowService {

    private final DeliveryFlowComponent component;

    public DeliveryFlowServiceImpl(DeliveryFlowComponent component) {
        this.component = component;
    }

    @Override
    public String createOrder(String order) {

        return component.createDeliveryFlow(order);
    }
}
