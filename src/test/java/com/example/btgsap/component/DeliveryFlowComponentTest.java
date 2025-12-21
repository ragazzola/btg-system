package com.example.btgsap.component;

import com.example.btgsap.component.DeliveryFlow.impl.DeliveryFlowComponentImpl;
import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.dto.HistoryDTO;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.domain.model.HistoryOrder;
import com.example.btgsap.mapper.DeliveryMapper;
import com.example.btgsap.mapper.HistoryMapper;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import com.example.btgsap.repository.DeliveryRepository;
import com.example.btgsap.repository.HistoryOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class DeliveryFlowComponentTest {
    @Mock
    private DeliveryRepository repository;

    @Mock
    private DeliveryOutboxRepository outboxRepository;

    @Mock
    private DeliveryMapper deliveryMapper;

    @Mock
    private HistoryOrderRepository historyOrderRepository;

    @Mock
    private HistoryMapper historyMapper;

    private DeliveryFlowComponentImpl component;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        component = new DeliveryFlowComponentImpl(repository, outboxRepository, deliveryMapper, historyOrderRepository, historyMapper);
    }

    @Test
    void createDeliveryFlow_shouldSaveDeliveryAndOutboxAndReturnDto() {
        String details = "pedido-details";
        DeliveryDTO expectedDto = mock(DeliveryDTO.class);

        when(repository.save(any(Delivery.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(deliveryMapper.toDeliveryDto(any(Delivery.class))).thenReturn(expectedDto);

        DeliveryDTO result = component.createDeliveryFlow(details);

        assertSame(expectedDto, result);

        ArgumentCaptor<Delivery> captor = ArgumentCaptor.forClass(Delivery.class);
        verify(repository, times(1)).save(captor.capture());
        Delivery saved = captor.getValue();
        assertNotNull(saved);
        assertEquals(details, saved.getDetails());
        assertEquals("CREATED", saved.getStatus());

        verify(outboxRepository, times(1)).save(any());
        verify(deliveryMapper, times(1)).toDeliveryDto(any(Delivery.class));
    }

    @Test
    void getDeliveryOrder_shouldReturnMappedDto() {
        String orderId = "order-123";
        Delivery model = mock(Delivery.class);
        DeliveryDTO dto = mock(DeliveryDTO.class);

        when(repository.findByOrderId(orderId)).thenReturn(model);
        when(deliveryMapper.toDeliveryDto(model)).thenReturn(dto);

        DeliveryDTO result = component.getDeliveryOrder(orderId);

        assertSame(dto, result);
        verify(repository, times(1)).findByOrderId(orderId);
        verify(deliveryMapper, times(1)).toDeliveryDto(model);
    }

    @Test
    void getHistoryById_shouldMapAllHistoryEntries() {
        String orderId = "order-456";
        HistoryOrder history = mock(HistoryOrder.class);
        HistoryDTO historyDTO = mock(HistoryDTO.class);

        when(historyOrderRepository.findAllByOrderId(orderId)).thenReturn(Collections.singletonList(history));
        when(historyMapper.toHistoryDto(history)).thenReturn(historyDTO);

        List<HistoryDTO> result = component.getHistoryById(orderId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertSame(historyDTO, result.get(0));

        verify(historyOrderRepository, times(1)).findAllByOrderId(orderId);
        verify(historyMapper, times(1)).toHistoryDto(history);
    }
}
