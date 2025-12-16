package com.example.btgsap.service.impl;

import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.repository.DeliveryRepository;
import com.example.btgsap.service.DeliveryFlowService;
import org.springframework.stereotype.Service;

@Service
public class DeliveryFlowServiceImpl implements DeliveryFlowService {

    private final DeliveryRepository repository;

    public DeliveryFlowServiceImpl(DeliveryRepository repository) {
        this.repository = repository;
    }

    @Override
    public String createOrder(String order) {
         Delivery deliveryOrder = Delivery.builder()
                 .orderId("First-order")
                 .status("CREATED")
                 .details(order)
                 .build();
        Delivery saved = repository.save(deliveryOrder);
        System.out.println("Consulta no banco: " + repository.getReferenceById(saved.getId()));
        return saved + " - Processed by DeliveryFlowServiceImpl";
    }
}
