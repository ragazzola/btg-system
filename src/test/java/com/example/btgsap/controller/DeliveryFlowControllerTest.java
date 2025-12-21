package com.example.btgsap.controller;

import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.dto.HistoryDTO;
import com.example.btgsap.service.DeliveryFlowService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeliveryFlowControllerTest {

    @Mock
    private DeliveryFlowService deliveryFlowService;

    private DeliveryFlowController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new DeliveryFlowController(deliveryFlowService);
    }

    @Test
    void createDeliveryFlow_shouldDelegateAndReturnDto() {
        DeliveryDTO dto = mock(DeliveryDTO.class);
        when(deliveryFlowService.createOrder("Delivery flow created successfully")).thenReturn(dto);

        ResponseEntity<DeliveryDTO> response = controller.createDeliveryFlow();

        assertSame(dto, response.getBody());
        verify(deliveryFlowService, times(1)).createOrder("Delivery flow created successfully");
    }

    @Test
    void deliveryFlowDetail_shouldDelegateAndReturnDto() {
        String orderId = "order-123";
        DeliveryDTO dto = mock(DeliveryDTO.class);
        when(deliveryFlowService.getOrderById(orderId)).thenReturn(dto);

        ResponseEntity<DeliveryDTO> response = controller.DeliveryFlowDetail(orderId);

        assertSame(dto, response.getBody());
        verify(deliveryFlowService, times(1)).getOrderById(orderId);
    }

    @Test
    void historyDetails_shouldDelegateAndReturnList() {
        String orderId = "order-456";
        HistoryDTO h = mock(HistoryDTO.class);
        List<HistoryDTO> list = List.of(h);
        when(deliveryFlowService.getHistoryById(orderId)).thenReturn(list);

        ResponseEntity<List<HistoryDTO>> response = controller.HistoryDetails(orderId);

        assertSame(list, response.getBody());
        verify(deliveryFlowService, times(1)).getHistoryById(orderId);
    }
}