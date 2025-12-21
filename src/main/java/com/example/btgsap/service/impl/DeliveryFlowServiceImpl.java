package com.example.btgsap.service.impl;

import com.example.btgsap.component.DeliveryFlow.DeliveryFlowComponent;
import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.dto.HistoryDTO;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.service.DeliveryFlowService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeliveryFlowServiceImpl implements DeliveryFlowService {

    private final DeliveryFlowComponent component;

    public DeliveryFlowServiceImpl(DeliveryFlowComponent component) {
        this.component = component;
    }

    @Override
    public DeliveryDTO createOrder(String order) {return component.createDeliveryFlow(order);}

    @Override
    public DeliveryDTO getOrderById(String orderId) {
        return component.getDeliveryOrder(orderId);
    }

    @Override
    public List<HistoryDTO> getHistoryById(String orderId) {
        return component.getHistoryById(orderId);
    }

}
