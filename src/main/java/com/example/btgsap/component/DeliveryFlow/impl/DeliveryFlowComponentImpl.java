package com.example.btgsap.component.DeliveryFlow.impl;

import com.example.btgsap.component.DeliveryFlow.DeliveryFlowComponent;
import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.dto.HistoryDTO;
import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.domain.model.HistoryOrder;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.exception.ResourceNotFoundException;
import com.example.btgsap.mapper.DeliveryMapper;
import com.example.btgsap.mapper.HistoryMapper;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import com.example.btgsap.repository.DeliveryRepository;
import com.example.btgsap.repository.HistoryOrderRepository;
import com.example.btgsap.util.UuidUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DeliveryFlowComponentImpl implements DeliveryFlowComponent {

    private final DeliveryRepository repository;
    private final DeliveryOutboxRepository outboxRepository;
    private final DeliveryMapper deliveryMapper;
    private final HistoryOrderRepository historyOrderRepository;
    private final HistoryMapper historyMapper;

    public DeliveryFlowComponentImpl(DeliveryRepository repository, DeliveryOutboxRepository outboxRepository, DeliveryMapper deliveryMapper, HistoryOrderRepository historyOrderRepository, HistoryMapper historyMapper) {
        this.repository = repository;
        this.outboxRepository = outboxRepository;
        this.deliveryMapper = deliveryMapper;
        this.historyOrderRepository = historyOrderRepository;
        this.historyMapper = historyMapper;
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

    @Transactional
    public void save(Delivery order) {
        repository.save(order);
        var deliveryOutbox = new DeliveryOutbox().fromDelivery(order);
        outboxRepository.save(deliveryOutbox);
    }

    @Override
    public DeliveryDTO getDeliveryOrder(String orderId) {
        Delivery model = repository.findByOrderId(orderId);
        if(model == null) {
            throw new ResourceNotFoundException("Delivery order not found for orderId: " + orderId);
        }
        return deliveryMapper.toDeliveryDto(repository.findByOrderId(orderId));
    }

    @Override
    public List<HistoryDTO> getHistoryById(String orderId) {
        List<HistoryDTO> dtoList = new ArrayList<>();
        List<HistoryOrder> model = historyOrderRepository.findAllByOrderId(orderId);
        if(model.isEmpty()) {
         throw new ResourceNotFoundException("No history found for orderId: " + orderId);
        }
        model.forEach(detail ->
                        dtoList.add(historyMapper.toHistoryDto(detail)));
        return dtoList;
    }

}
