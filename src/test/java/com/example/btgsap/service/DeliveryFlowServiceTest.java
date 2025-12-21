package com.example.btgsap.service;

import com.example.btgsap.component.DeliveryFlow.DeliveryFlowComponent;
import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.dto.HistoryDTO;
import com.example.btgsap.service.impl.DeliveryFlowServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
public class DeliveryFlowServiceTest {
    @Mock
    private DeliveryFlowComponent component;

    private DeliveryFlowServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new DeliveryFlowServiceImpl(component);
    }

    @Test
    void createOrder_deveDelegarParaComponent() {
        String payload = "Delivery flow created successfully";
        DeliveryDTO dto = mock(DeliveryDTO.class);
        when(component.createDeliveryFlow(payload)).thenReturn(dto);

        DeliveryDTO result = service.createOrder(payload);

        assertSame(dto, result);
        verify(component, times(1)).createDeliveryFlow(payload);
    }

    @Test
    void getOrderById_deveDelegarParaComponent() {
        String orderId = "order-123";
        DeliveryDTO dto = mock(DeliveryDTO.class);
        when(component.getDeliveryOrder(orderId)).thenReturn(dto);

        DeliveryDTO result = service.getOrderById(orderId);

        assertSame(dto, result);
        verify(component, times(1)).getDeliveryOrder(orderId);
    }

    @Test
    void getHistoryById_deveDelegarParaComponent() {
        String orderId = "order-456";
        HistoryDTO history = mock(HistoryDTO.class);
        List<HistoryDTO> list = List.of(history);
        when(component.getHistoryById(orderId)).thenReturn(list);

        List<HistoryDTO> result = service.getHistoryById(orderId);

        assertSame(list, result);
        verify(component, times(1)).getHistoryById(orderId);
    }
}
