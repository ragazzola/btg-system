package com.example.btgsap.controller;

import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.service.DeliveryFlowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = {"/delivery-flow"})
public class DeliveryFlowController {

    private final DeliveryFlowService deliveryFlowService;

    public DeliveryFlowController(DeliveryFlowService deliveryFlowService) {
        this.deliveryFlowService = deliveryFlowService;
    }

    @PostMapping(value = "/create")
    public ResponseEntity<Delivery> createDeliveryFlow() {
        return ResponseEntity.ok(
                deliveryFlowService.createOrder("Delivery flow created successfully"));
    }

    @GetMapping(value = "/details")
    public ResponseEntity<Delivery> listDeliveryFlows(
            @RequestHeader(value = "orderId") String orderId) {
        return ResponseEntity.ok(deliveryFlowService.getOrderById(orderId));
    }
}
