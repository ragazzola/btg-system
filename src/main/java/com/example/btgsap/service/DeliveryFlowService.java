package com.example.btgsap.service;

import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.dto.HistoryDTO;
import com.example.btgsap.domain.model.Delivery;

import java.util.List;

public interface DeliveryFlowService {

    DeliveryDTO createOrder(String order);
    DeliveryDTO getOrderById(String orderId);
    List<HistoryDTO> getHistoryById(String orderId);
}
