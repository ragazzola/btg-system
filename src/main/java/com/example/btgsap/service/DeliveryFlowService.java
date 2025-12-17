package com.example.btgsap.service;

public interface DeliveryFlowService {

    String createOrder(String order);
    Void updateOrder(String order);
    String getAllOrders();
}
