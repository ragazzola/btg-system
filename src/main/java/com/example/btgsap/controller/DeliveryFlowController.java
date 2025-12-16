package com.example.btgsap.controller;

import com.example.btgsap.component.DeliveryFlowComponent.DeliveryFlowComponent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/delivery-flow"})
public class DeliveryFlowController {

    @Autowired
    DeliveryFlowComponent deliveryFlowComponent;

    @PostMapping(value = "/create")
    public ResponseEntity<String> createDeliveryFlow() {
        return ResponseEntity.ok(
                deliveryFlowComponent.createDeliveryFlow("Delivery flow created successfully"));
    }
}
