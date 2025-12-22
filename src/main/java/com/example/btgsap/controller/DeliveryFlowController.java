package com.example.btgsap.controller;

import com.example.btgsap.domain.dto.DeliveryDTO;
import com.example.btgsap.domain.dto.HistoryDTO;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.service.DeliveryFlowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = {"/delivery-flow"})
public class DeliveryFlowController {

    private final DeliveryFlowService deliveryFlowService;

    public DeliveryFlowController(DeliveryFlowService deliveryFlowService) {
        this.deliveryFlowService = deliveryFlowService;
    }

    @PostMapping(value = "/create")
    public ResponseEntity<DeliveryDTO> createDeliveryFlow() {
        return ResponseEntity.ok(
                deliveryFlowService.createOrder("Delivery flow created successfully"));
    }

    @GetMapping(value = "/details/{orderId}")
    public ResponseEntity<DeliveryDTO> DeliveryFlowDetail(
            @PathVariable(value = "orderId") String orderId) {
        return ResponseEntity.ok(deliveryFlowService.getOrderById(orderId));
    }

    @GetMapping(value = "/history/{orderId}")
    public ResponseEntity<List<HistoryDTO>> HistoryDetails(
            @PathVariable(value = "orderId") String orderId) {
        return ResponseEntity.ok(deliveryFlowService.getHistoryById(orderId));
    }
}
