package com.example.btgsap.events.consumer;

import com.example.btgsap.component.DeliveryHistory.DeliveryHistoryComponent;
import com.example.btgsap.domain.model.HistoryOrder;
import com.example.btgsap.mapper.HistoryMapper;
import com.example.btgsap.parser.DeliveryOutboxParser;
import com.example.btgsap.service.ProcessOrderService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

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
            // processar evento (ex.: gravar no DB, chamar outro serviço, etc.)
            System.out.println("Evento recebido. key=" + " payload=" + newHistory);
            // confirmar offset após processamento
            ack.acknowledge();
        } catch (Exception e) {
            // log mínimo; decidir política de retry/nack conforme necessário
            System.err.println("Falha ao processar evento: " + e.getMessage());
            // confirmar para não travar consumo simples; em produção, implementar retry/dead-letter
        }
    }

    @KafkaListener(topics = "process-order-topic", containerFactory = "kafkaListenerContainerFactory")
    public void listenProcess(ConsumerRecord<String, String> record, Acknowledgment ack) {
        String orderId = record.value();
        try {
            service.processOrder(orderId);
            // processar evento (ex.: gravar no DB, chamar outro serviço, etc.)
            // System.out.println("Evento recebido." + "payload=" + newHistory);
            // confirmar offset após processamento
            ack.acknowledge();
        } catch (Exception e) {
            // log mínimo; decidir política de retry/nack conforme necessário
            System.err.println("Falha ao processar evento: " + e.getMessage());
            ack.acknowledge();
            // confirmar para não travar consumo simples; em produção, implementar retry/dead-letter
        }
    }
}

