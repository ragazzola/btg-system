// File: src/test/java/com/example/btgsap/service/impl/ProcessOrderServiceImplTest.java
package com.example.btgsap.service;

import com.example.btgsap.component.ProcessFlow.ProcessOrderComponent;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.parser.DeliveryParser;
import com.example.btgsap.repository.DeliveryRepository;
import com.example.btgsap.service.impl.ProcessOrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProcessOrderServiceImplTest {

    @Mock
    private ProcessOrderComponent processOrderComponent;

    @Mock
    private DeliveryRepository deliveryRepository;

    private ProcessOrderServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new ProcessOrderServiceImpl(processOrderComponent, deliveryRepository);
    }

    @Test
    void whenNoExisting_shouldCallProcessOrderComponent() {
        Delivery parsed = mock(Delivery.class);
        when(parsed.getOrderId()).thenReturn("order-1");

        try (MockedStatic<DeliveryParser> mocked = Mockito.mockStatic(DeliveryParser.class)) {
            mocked.when(() -> DeliveryParser.fromString("payload")).thenReturn(parsed);
            when(deliveryRepository.findByOrderId("order-1")).thenReturn(null);

            service.processOrder("payload");

            verify(processOrderComponent, times(1)).processOrder(parsed);
            verify(deliveryRepository, times(1)).findByOrderId("order-1");
        }
    }

    @Test
    void whenExistingIsDelivered_shouldNotCallComponent() {
        Delivery parsed = mock(Delivery.class);
        Delivery existing = mock(Delivery.class);

        when(parsed.getOrderId()).thenReturn("order-2");
        when(parsed.getStatus()).thenReturn("DELIVERED");
        when(existing.getStatus()).thenReturn("DELIVERED");

        try (MockedStatic<DeliveryParser> mocked = Mockito.mockStatic(DeliveryParser.class)) {
            mocked.when(() -> DeliveryParser.fromString("payload")).thenReturn(parsed);
            when(deliveryRepository.findByOrderId("order-2")).thenReturn(existing);

            service.processOrder("payload");

            verify(processOrderComponent, never()).processOrder(any());
        }
    }

    @Test
    void whenInvalidTransition_shouldThrowIllegalStateException() {
        Delivery parsed = mock(Delivery.class);
        Delivery existing = mock(Delivery.class);

        when(parsed.getOrderId()).thenReturn("order-3");
        when(parsed.getStatus()).thenReturn("CREATED"); // target
        when(existing.getStatus()).thenReturn("IN_TRANSIT"); // current - assume cannot go back to CREATED

        try (MockedStatic<DeliveryParser> mocked = Mockito.mockStatic(DeliveryParser.class)) {
            mocked.when(() -> DeliveryParser.fromString("payload")).thenReturn(parsed);
            when(deliveryRepository.findByOrderId("order-3")).thenReturn(existing);

            assertThrows(IllegalStateException.class, () -> service.processOrder("payload"));
            verify(processOrderComponent, never()).processOrder(any());
        }
    }

    @Test
    void whenExistingHasInvalidStatus_shouldThrowIllegalArgumentException() {
        Delivery parsed = mock(Delivery.class);
        Delivery existing = mock(Delivery.class);

        when(parsed.getOrderId()).thenReturn("order-4");
        when(existing.getStatus()).thenReturn(null); // invalid

        try (MockedStatic<DeliveryParser> mocked = Mockito.mockStatic(DeliveryParser.class)) {
            mocked.when(() -> DeliveryParser.fromString("payload")).thenReturn(parsed);
            when(deliveryRepository.findByOrderId("order-4")).thenReturn(existing);

            assertThrows(IllegalArgumentException.class, () -> service.processOrder("payload"));
            verify(processOrderComponent, never()).processOrder(any());
        }
    }
}
