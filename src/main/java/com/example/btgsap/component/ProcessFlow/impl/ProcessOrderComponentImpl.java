package com.example.btgsap.component.ProcessFlow.impl;

import com.example.btgsap.component.ProcessFlow.ProcessOrderComponent;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import com.example.btgsap.repository.DeliveryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

@Component
public class ProcessOrderComponentImpl implements ProcessOrderComponent {
    private final DeliveryRepository deliveryRepository;
    private final DeliveryOutboxRepository outboxRepository;


    public ProcessOrderComponentImpl(DeliveryRepository deliveryRepository, DeliveryOutboxRepository outboxRepository) {
        this.deliveryRepository = deliveryRepository;
        this.outboxRepository = outboxRepository;
    }

    @Override
    @Transactional
    public void processOrder(Delivery deliveryToProcess) {
        deliveryRepository.save(deliveryToProcess);
        var deliveryOutbox = new DeliveryOutbox().fromDelivery(deliveryToProcess);
        outboxRepository.save(deliveryOutbox);
    }
}
