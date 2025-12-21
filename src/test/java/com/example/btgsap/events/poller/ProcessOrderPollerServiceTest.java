package com.example.btgsap.events.poller;

import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.events.producer.impl.EventProducerImpl;
import com.example.btgsap.repository.DeliveryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

class ProcessOrderPollerServiceTest {

    private DeliveryRepository deliveryRepository;
    private EventProducerImpl eventProducer;
    private ProcessOrderPollerService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        deliveryRepository = mock(DeliveryRepository.class);
        eventProducer = mock(EventProducerImpl.class);
        service = new ProcessOrderPollerService(deliveryRepository, eventProducer);
    }

    @Test
    void pollAndPublishOrdersToProcess_shouldUpdateStatusesAndPublish() {
        Delivery created = mock(Delivery.class);
        Delivery inTransit = mock(Delivery.class);

        when(created.getStatus()).thenReturn(String.valueOf(DeliveryStatus.CREATED));
        when(inTransit.getStatus()).thenReturn(String.valueOf(DeliveryStatus.IN_TRANSIT));

        when(created.toString()).thenReturn("created-payload");
        when(inTransit.toString()).thenReturn("in-transit-payload");

        List<Delivery> createdList = new ArrayList<>();
        createdList.add(created);
        List<Delivery> inTransitList = new ArrayList<>();
        inTransitList.add(inTransit);

        when(deliveryRepository.findAllByStatus(String.valueOf(DeliveryStatus.CREATED))).thenReturn(createdList);
        when(deliveryRepository.findAllByStatus(String.valueOf(DeliveryStatus.IN_TRANSIT))).thenReturn(inTransitList);

        service.pollAndPublishOrdersToProcess();

        verify(deliveryRepository, times(1)).findAllByStatus(String.valueOf(DeliveryStatus.CREATED));
        verify(deliveryRepository, times(1)).findAllByStatus(String.valueOf(DeliveryStatus.IN_TRANSIT));

        verify(created, times(1)).setStatus(String.valueOf(DeliveryStatus.IN_TRANSIT));
        verify(inTransit, times(1)).setStatus(String.valueOf(DeliveryStatus.DELIVERED));

        verify(eventProducer, times(1)).publishEvent(eq("process-order-topic"), eq("created-payload"));
        verify(eventProducer, times(1)).publishEvent(eq("process-order-topic"), eq("in-transit-payload"));
    }

    @Test
    void pollAndPublishOrdersToProcess_whenNoOrders_shouldNotPublish() {
        when(deliveryRepository.findAllByStatus(String.valueOf(DeliveryStatus.CREATED))).thenReturn(Collections.emptyList());
        when(deliveryRepository.findAllByStatus(String.valueOf(DeliveryStatus.IN_TRANSIT))).thenReturn(Collections.emptyList());

        service.pollAndPublishOrdersToProcess();

        verify(eventProducer, never()).publishEvent(anyString(), anyString());
        verify(deliveryRepository, times(1)).findAllByStatus(String.valueOf(DeliveryStatus.CREATED));
        verify(deliveryRepository, times(1)).findAllByStatus(String.valueOf(DeliveryStatus.IN_TRANSIT));
    }
}
