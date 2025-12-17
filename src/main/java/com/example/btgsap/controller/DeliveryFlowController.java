package com.example.btgsap.controller;

import com.example.btgsap.component.DeliveryFlowComponent.DeliveryFlowComponent;
import com.example.btgsap.service.DeliveryFlowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @PatchMapping(value = "/update" )
    public ResponseEntity<String> updateDeliveryFlow() {
        return ResponseEntity.ok("Delivery flow updated successfully");
    }
}
