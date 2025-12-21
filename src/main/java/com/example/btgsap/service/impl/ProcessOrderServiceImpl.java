package com.example.btgsap.service.impl;

import com.example.btgsap.component.ProcessFlow.ProcessOrderComponent;
import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.mapper.DeliveryMapper;
import com.example.btgsap.parser.DeliveryParser;
import com.example.btgsap.repository.DeliveryRepository;
import com.example.btgsap.repository.HistoryOrderRepository;
import com.example.btgsap.service.ProcessOrderService;
import org.springframework.stereotype.Service;

@Service
public class ProcessOrderServiceImpl implements ProcessOrderService {

    private final ProcessOrderComponent processOrderComponent;
    private final DeliveryRepository deliveryRepository;
    public ProcessOrderServiceImpl(ProcessOrderComponent processOrderComponent, DeliveryRepository deliveryRepository) {
        this.processOrderComponent = processOrderComponent;
        this.deliveryRepository = deliveryRepository;
    }

    //Regras de maquina de estados para processar o pedido
    //Se ele ja estiver no status final, nao pode voltar pros anteriores e no semifinal a mesma coisa
    @Override
    public void processOrder(String order) {
        Delivery deliveryToProcess = DeliveryParser.fromString(order);

        Delivery existing = deliveryRepository.findByOrderId(deliveryToProcess.getOrderId());

        if (existing != null) {
            DeliveryStatus currentStatus = parseStatus(existing.getStatus());
            DeliveryStatus targetStatus = parseStatus(deliveryToProcess.getStatus());

            if (currentStatus == DeliveryStatus.DELIVERED) {
                System.out.println("Order already in final status, cannot be processed further.");
                return;
            }

            if (!currentStatus.canTransitionTo(targetStatus)) {
                throw new IllegalStateException("Transição inválida: " + currentStatus + " -> " + targetStatus);
            }
        }
        processOrderComponent.processOrder(deliveryToProcess);
        System.out.println("Order processed: " + order);
    }

    private DeliveryStatus parseStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status inválido: " + status);
        }
        try {
            return DeliveryStatus.valueOf(status.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Status desconhecido: " + status, ex);
        }
    }
}
