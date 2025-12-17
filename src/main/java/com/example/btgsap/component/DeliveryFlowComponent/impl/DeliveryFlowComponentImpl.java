package com.example.btgsap.component.DeliveryFlowComponent.impl;

import com.example.btgsap.component.DeliveryFlowComponent.DeliveryFlowComponent;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.repository.DeliveryRepository;
import com.example.btgsap.service.DeliveryFlowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DeliveryFlowComponentImpl implements DeliveryFlowComponent {

    private final DeliveryRepository repository;

    public DeliveryFlowComponentImpl(DeliveryRepository repository) {
        this.repository = repository;
    }

    @Override
    public String createDeliveryFlow(String order) {

        Delivery deliveryOrder = Delivery.builder()
                .orderId("Second-order")
                .status("CREATED")
                .details(order)
                .build();
        Delivery saved = repository.save(deliveryOrder);
        System.out.println("Consulta no banco: " + repository.getReferenceById(saved.getId()));
        System.out.println(repository.findAll());
        return saved + " - Processed by DeliveryFlowServiceImpl";
    }

    @Override
    public Void updateDeliveryFlow(String order) {

        return null;
    }


}
