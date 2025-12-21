package com.example.btgsap.events.producer;

import com.example.btgsap.events.producer.impl.EventProducerImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventProducerImplTest {

    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;

    @Mock
    private SendResult<String, String> sendResult;

    private EventProducerImpl producer;

    @BeforeEach
    void setUp() {
        producer = new EventProducerImpl(kafkaTemplate);
    }

    @Test
    void publishEvent_success_shouldCallKafkaTemplateSend() {
        String topic = "test-topic";
        String value = "payload";

        CompletableFuture<SendResult<String, String>> future = CompletableFuture.completedFuture(sendResult);
        when(kafkaTemplate.send(topic, value)).thenReturn(future);

        // Should not throw
        producer.publishEvent(topic, value);

        verify(kafkaTemplate, times(1)).send(topic, value);
    }

    @Test
    void publishEvent_failure_shouldCallKafkaTemplateSendAndHandleException() {
        String topic = "test-topic";
        String value = "payload-error";

        CompletableFuture<SendResult<String, String>> failed = new CompletableFuture<>();
        failed.completeExceptionally(new RuntimeException("send failed"));
        when(kafkaTemplate.send(topic, value)).thenReturn(failed);

        // Should not propagate exception
        producer.publishEvent(topic, value);

        verify(kafkaTemplate, times(1)).send(topic, value);
    }
}