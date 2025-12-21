package com.example.btgsap.events.consumer;

import com.example.btgsap.component.DeliveryHistory.DeliveryHistoryComponent;
import com.example.btgsap.domain.model.HistoryOrder;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.mapper.HistoryMapper;
import com.example.btgsap.parser.DeliveryOutboxParser;
import com.example.btgsap.service.ProcessOrderService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.support.Acknowledgment;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeliveryConsumerTest {

    @Mock
    private HistoryMapper historyMapper;

    @Mock
    private DeliveryHistoryComponent historyComponent;

    @Mock
    private ProcessOrderService processOrderService;

    private DeliveryConsumer consumer;

    @BeforeEach
    void setUp() {
        consumer = new DeliveryConsumer(historyMapper, historyComponent, processOrderService);

    }

    @Test
    void listenCreate_shouldMapRecordHistoryAndAcknowledge() {
        String payload = "{\"dummy\":\"payload\"}";
        DeliveryOutbox parsed = new DeliveryOutbox();
        HistoryOrder historyOrder = mock(HistoryOrder.class);
        Acknowledgment ack = mock(Acknowledgment.class);

        try (MockedStatic<DeliveryOutboxParser> mocked = Mockito.mockStatic(DeliveryOutboxParser.class)) {
            mocked.when(() -> DeliveryOutboxParser.fromString(payload)).thenReturn(parsed);
            when(historyMapper.toHistoryOrder(parsed)).thenReturn(historyOrder);

            ConsumerRecord<String, String> record = new ConsumerRecord<>("create-order-topic", 0, 0L, "key", payload);
            consumer.listenCreate(record, ack);

            verify(historyMapper, times(1)).toHistoryOrder(parsed);
            verify(historyComponent, times(1)).recordDeliveryHistory(historyOrder);
            verify(ack, times(1)).acknowledge();
        }
    }

    @Test
    void listenCreate_whenMapperThrows_shouldNotAcknowledge() {
        String payload = "{\"bad\":\"payload\"}";
        DeliveryOutbox parsed = new DeliveryOutbox();
        Acknowledgment ack = mock(Acknowledgment.class);

        try (MockedStatic<DeliveryOutboxParser> mocked = Mockito.mockStatic(DeliveryOutboxParser.class)) {
            mocked.when(() -> DeliveryOutboxParser.fromString(payload)).thenReturn(parsed);
            when(historyMapper.toHistoryOrder(parsed)).thenThrow(new RuntimeException("map error"));

            ConsumerRecord<String, String> record = new ConsumerRecord<>("create-order-topic", 0, 0L, "key", payload);
            consumer.listenCreate(record, ack);

            verify(historyMapper, times(1)).toHistoryOrder(parsed);
            verify(historyComponent, never()).recordDeliveryHistory(any());
            verify(ack, never()).acknowledge();
        }
    }

    @Test
    void listenProcess_shouldCallServiceAndAcknowledge() {
        String orderId = "order-123";
        Acknowledgment ack = mock(Acknowledgment.class);

        ConsumerRecord<String, String> record = new ConsumerRecord<>("process-order-topic", 0, 0L, "key", orderId);
        consumer.listenProcess(record, ack);

        verify(processOrderService, times(1)).processOrder(orderId);
        verify(ack, times(1)).acknowledge();
    }

    @Test
    void listenProcess_whenServiceThrows_shouldAcknowledge() {
        String orderId = "order-456";
        Acknowledgment ack = mock(Acknowledgment.class);

        doThrow(new RuntimeException("service error")).when(processOrderService).processOrder(orderId);

        ConsumerRecord<String, String> record = new ConsumerRecord<>("process-order-topic", 0, 0L, "key", orderId);
        consumer.listenProcess(record, ack);

        verify(processOrderService, times(1)).processOrder(orderId);
        verify(ack, times(1)).acknowledge();
    }
}