package com.example.btgsap.events.producer.impl;

import com.example.btgsap.events.producer.EventProducer;
import org.springframework.stereotype.Component;

@Component
public class EventProducerImpl implements EventProducer {
    @Override
    public void publishEvent(String topic, String key, String value) {

    }
}
