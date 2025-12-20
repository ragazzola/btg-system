package com.example.btgsap.events.consumer;

import com.example.btgsap.component.DeliveryHistory.DeliveryHistoryComponent;
import com.example.btgsap.domain.model.HistoryOrder;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.mapper.HistoryMapper;
import com.example.btgsap.parser.DeliveryOutboxParser;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class DeliveryConsumer {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HistoryMapper historyMapper;
    private final DeliveryHistoryComponent component;

    public DeliveryConsumer(HistoryMapper historyMapper, DeliveryHistoryComponent component) {
        this.historyMapper = historyMapper;
        this.component = component;
    }

    @KafkaListener(topics = "meu-topico", containerFactory = "kafkaListenerContainerFactory")
    public void listen(ConsumerRecord<String, String> record, Acknowledgment ack) {
        String key = record.key();
        String payload = record.value();
        try {
            HistoryOrder newHistory = historyMapper.toHistoryOrder(DeliveryOutboxParser.fromString(payload));
            component.recordDeliveryHistory(newHistory);
            // processar evento (ex.: gravar no DB, chamar outro serviço, etc.)
            System.out.println("Evento recebido. key=" + key + " payload=" + newHistory);
            // confirmar offset após processamento
            ack.acknowledge();
        } catch (Exception e) {
            // log mínimo; decidir política de retry/nack conforme necessário
            System.err.println("Falha ao processar evento: " + e.getMessage());
            // confirmar para não travar consumo simples; em produção, implementar retry/dead-letter
        }
    }
}

