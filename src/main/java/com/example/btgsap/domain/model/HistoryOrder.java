package com.example.btgsap.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.type.descriptor.DateTimeUtils;

@Entity
@Table(name = "history-order")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoryOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String orderId;
    private String userStatus;
    private String updateAt;
}

