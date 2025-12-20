package com.example.btgsap.component.DeliveryFlow.impl;

import com.example.btgsap.component.DeliveryFlow.DeliveryFlowComponent;
import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import com.example.btgsap.repository.DeliveryRepository;
import com.example.btgsap.util.UuidUtil;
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
    public Delivery createDeliveryFlow(String order) {

        Delivery deliveryOrder = Delivery.builder()
                .orderId(UuidUtil.newOrderUuid("delivery","order"))
                .status(DeliveryStatus.CREATED.toString())
                .details(order)
                .build();

        save(deliveryOrder);
        //Delivery saved = repository.save(deliveryOrder);
        System.out.println("Consulta no banco: " + repository.getReferenceById(deliveryOrder.getId()));
        System.out.println(repository.findAll());
        return deliveryOrder;
    }

    @Override
    public void updateDeliveryFlow(String order) {

        save(Delivery.builder()
                .id(2L)
                .orderId("Second-order")
                .status(DeliveryStatus.DELIVERED.toString())
                .details(order)
                .build());
    }

    @Transactional
    public void save(Delivery order) {
        //order.setStatus("Aguardando entrega 4");
        repository.save(order);
        var deliveryOutbox = new DeliveryOutbox().fromDelivery(order);
        outboxRepository.save(deliveryOutbox);
    }

    @Override
    public Delivery getDeliveryOrder(String orderId) {
        return repository.findByOrderId(orderId);
    }


}
