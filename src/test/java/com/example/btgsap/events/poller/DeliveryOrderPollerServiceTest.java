package com.example.btgsap.events.poller;

import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.events.producer.impl.EventProducerImpl;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeliveryOrderPollerServiceTest {

    @Mock
    private DeliveryOutboxRepository deliveryOutboxRepository;

    @Mock
    private EventProducerImpl eventProducer;

    private DeliveryOrderPollerService service;

    @BeforeEach
    void setUp() {
        service = new DeliveryOrderPollerService(deliveryOutboxRepository, eventProducer);
    }

    @Test
    void shouldPublishAllOutboxEntriesAndDeleteThem() {
        DeliveryOutbox out1 = mock(DeliveryOutbox.class);
        DeliveryOutbox out2 = mock(DeliveryOutbox.class);

        when(out1.toString()).thenReturn("payload-1");
        when(out2.toString()).thenReturn("payload-2");

        when(deliveryOutboxRepository.findAll()).thenReturn(Arrays.asList(out1, out2));

        service.pollAndPublishOrders();

        verify(eventProducer, times(1)).publishEvent("create-order-topic", "payload-1");
        verify(eventProducer, times(1)).publishEvent("create-order-topic", "payload-2");

        verify(deliveryOutboxRepository, times(1)).delete(out1);
        verify(deliveryOutboxRepository, times(1)).delete(out2);
    }

    @Test
    void shouldContinueProcessingWhenPublishFailsForOneEntry() {
        DeliveryOutbox good = mock(DeliveryOutbox.class);
        DeliveryOutbox bad = mock(DeliveryOutbox.class);

        when(good.toString()).thenReturn("good-payload");
        when(bad.toString()).thenReturn("bad-payload");

        when(deliveryOutboxRepository.findAll()).thenReturn(Arrays.asList(bad, good));

        // Simulate failure for the bad entry
        doThrow(new RuntimeException("publish failed")).when(eventProducer).publishEvent("create-order-topic", "bad-payload");
        // Successful publish for good entry (no setup needed)

        // Should not throw
        service.pollAndPublishOrders();

        // bad publish attempted, but delete should not be called for bad
        verify(eventProducer, times(1)).publishEvent("create-order-topic", "bad-payload");
        verify(deliveryOutboxRepository, never()).delete(bad);

        // good publish and delete should happen
        verify(eventProducer, times(1)).publishEvent("create-order-topic", "good-payload");
        verify(deliveryOutboxRepository, times(1)).delete(good);
    }

    @Test
    void shouldDoNothingWhenNoOutboxEntries() {
        when(deliveryOutboxRepository.findAll()).thenReturn(Collections.emptyList());

        service.pollAndPublishOrders();

        verify(eventProducer, never()).publishEvent(anyString(), anyString());
        verify(deliveryOutboxRepository, never()).delete(any());
    }
}
