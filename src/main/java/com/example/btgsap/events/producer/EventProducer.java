package com.example.btgsap.events.producer;

public interface EventProducer {
    void publishEvent(String topic, String key, String value);
}
