package com.example.btgsap.controller;

import com.example.btgsap.component.DeliveryFlowComponent.DeliveryFlowComponent;
import com.example.btgsap.service.DeliveryFlowService;
import org.springframework.beans.factory.annotation.Autowired;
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
    public ResponseEntity<String> createDeliveryFlow() {
        return ResponseEntity.ok(
                deliveryFlowService.createOrder("Delivery flow created successfully"));
    }

    @GetMapping(value = "/list")
    public ResponseEntity<String> listDeliveryFlows() {
        return ResponseEntity.ok(deliveryFlowService.getAllOrders());
    }

    @PatchMapping(value = "/update" )
    public ResponseEntity<Void> updateDeliveryFlow() {
        return ResponseEntity.ok(deliveryFlowService.updateOrder("order"));
    }
}
