package com.example.btgsap.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class historyOrder {

    @Entity
    @Table(name = "history-order")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class Delivery {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String orderId;
        private String status;
    }

}
