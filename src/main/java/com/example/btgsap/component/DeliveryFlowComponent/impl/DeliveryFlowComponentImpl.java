package com.example.btgsap.component.DeliveryFlowComponent.impl;

import com.example.btgsap.component.DeliveryFlowComponent.DeliveryFlowComponent;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import com.example.btgsap.repository.DeliveryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

@Component
public class DeliveryFlowComponentImpl implements DeliveryFlowComponent {

    private final DeliveryRepository repository;
    private final DeliveryOutboxRepository outboxRepository;

    public DeliveryFlowComponentImpl(DeliveryRepository repository, DeliveryOutboxRepository outboxRepository) {
        this.repository = repository;
        this.outboxRepository = outboxRepository;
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

        saveUpdate(Delivery.builder()
                .id(2L)
                .orderId("Second-order")
                .status("UPDATED")
                .details(order)
                .build());
        return null;
    }

    @Transactional
    public void saveUpdate(Delivery order) {
        order.setStatus("Aguardando entrega 4");
        repository.save(order);
        var deliveryOutbox = new DeliveryOutbox().fromDelivery(order);
        outboxRepository.save(deliveryOutbox);

    }

    @Override
    public String getAllDeliveryFlows() {
        return repository.findAll().toString();
    }


}
