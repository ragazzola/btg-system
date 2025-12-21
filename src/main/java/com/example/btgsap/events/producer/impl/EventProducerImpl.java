package com.example.btgsap.events.producer.impl;

import com.example.btgsap.events.producer.EventProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
public class EventProducerImpl implements EventProducer {

    private final KafkaTemplate <String, String> kafkaTemplate;

    public EventProducerImpl(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishEvent(String topic, String value) {
        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(topic, value);

        future.whenComplete((result, ex) -> {
            if (ex != null) {
               log.info("Failed to send message to topic " + topic + ": " + ex.getMessage());
            } else {
                log.info("Message sent to topic " + topic + " with offset " + result.getRecordMetadata().offset());
            }
        });
    }
}
