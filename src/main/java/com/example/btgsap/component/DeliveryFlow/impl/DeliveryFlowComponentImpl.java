package com.example.btgsap.component.DeliveryFlow.impl;

import com.example.btgsap.component.DeliveryFlow.DeliveryFlowComponent;
import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.mapper.DeliveryMapper;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import com.example.btgsap.repository.DeliveryRepository;
import com.example.btgsap.util.UuidUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

@Component
public class DeliveryFlowComponentImpl implements DeliveryFlowComponent {

    private final DeliveryRepository repository;
    private final DeliveryOutboxRepository outboxRepository;
    private final DeliveryMapper deliveryMapper;

    public DeliveryFlowComponentImpl(DeliveryRepository repository, DeliveryOutboxRepository outboxRepository, DeliveryMapper deliveryMapper) {
        this.repository = repository;
        this.outboxRepository = outboxRepository;
        this.deliveryMapper = deliveryMapper;
    }

    @Override
    public DeliveryDTO createDeliveryFlow(String order) {

        Delivery deliveryOrder = Delivery.builder()
                .orderId(UuidUtil.newOrderUuid("delivery","order"))
                .status(DeliveryStatus.CREATED.toString())
                .details(order)
                .build();

        save(deliveryOrder);
        System.out.println("Consulta no banco: " + repository.getReferenceById(deliveryOrder.getId()));
        System.out.println(repository.findAll());
        return deliveryMapper.toDeliveryDto(deliveryOrder);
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
        repository.save(order);
        var deliveryOutbox = new DeliveryOutbox().fromDelivery(order);
        outboxRepository.save(deliveryOutbox);
    }

    @Override
    public DeliveryDTO getDeliveryOrder(String orderId) {
        return deliveryMapper.toDeliveryDto(repository.findByOrderId(orderId));
    }

}
