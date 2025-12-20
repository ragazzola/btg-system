package com.example.btgsap.service;

import com.example.btgsap.domain.model.Delivery;

public interface DeliveryFlowService {

    Delivery createOrder(String order);
    Delivery getOrderById(String orderId);
}
