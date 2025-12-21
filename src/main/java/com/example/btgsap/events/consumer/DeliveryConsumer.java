package com.example.btgsap.events.consumer;

import com.example.btgsap.component.DeliveryHistory.DeliveryHistoryComponent;
import com.example.btgsap.domain.model.HistoryOrder;
import com.example.btgsap.mapper.HistoryMapper;
import com.example.btgsap.parser.DeliveryOutboxParser;
import com.example.btgsap.service.ProcessOrderService;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class DeliveryConsumer {

    private final HistoryMapper historyMapper;
    private final DeliveryHistoryComponent component;
    private final ProcessOrderService service;

    public DeliveryConsumer(HistoryMapper historyMapper, DeliveryHistoryComponent component, ProcessOrderService service) {
        this.historyMapper = historyMapper;
        this.component = component;
        this.service = service;
    }

    @KafkaListener(topics = "create-order-topic", containerFactory = "kafkaListenerContainerFactory")
    public void listenCreate(ConsumerRecord<String, String> record, Acknowledgment ack) {
        String payload = record.value();
        try {
            HistoryOrder newHistory = historyMapper.toHistoryOrder(DeliveryOutboxParser.fromString(payload));
            component.recordDeliveryHistory(newHistory);
            log.info("Create order event " + " payload=" + newHistory);
            ack.acknowledge();
        } catch (Exception e) {
            log.info("Failed to process event: "+payload+ " - " + e.getMessage());
        }
    }

    @KafkaListener(topics = "process-order-topic", containerFactory = "kafkaListenerContainerFactory")
    public void listenProcess(ConsumerRecord<String, String> record, Acknowledgment ack) {
        String order = record.value();
        try {
            log.info("Update order event recived= " + order);
            service.processOrder(order);
            ack.acknowledge();
        } catch (Exception e) {
            System.err.println("Failed to process event: "+order+ " - " + e.getMessage());
            ack.acknowledge();
        }
    }
}

