package com.example.btgsap.service;

import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.model.Delivery;

public interface DeliveryFlowService {

    DeliveryDTO createOrder(String order);
    DeliveryDTO getOrderById(String orderId);
}
