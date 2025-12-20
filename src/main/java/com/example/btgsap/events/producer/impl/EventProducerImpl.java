package com.example.btgsap.events.producer.impl;

import com.example.btgsap.events.producer.EventProducer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class EventProducerImpl implements EventProducer {

    private final KafkaTemplate <String, String> kafkaTemplate;

    public EventProducerImpl(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishEvent(String topic, String key, String value) {
        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(topic, key, value);

        future.whenComplete((result, ex) -> {
            if (ex != null) {
                System.err.println("Failed to send message to topic " + topic + ": " + ex.getMessage());
            } else {
                System.out.println("Message sent to topic " + topic + " with offset " + result.getRecordMetadata().offset());
            }
        });
    }
}
