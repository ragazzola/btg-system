package com.example.btgsap.domain.model;
import com.example.btgsap.domain.enums.DeliveryStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(
    name = "delivery",
    uniqueConstraints = @UniqueConstraint
            (name = "uk_history_order_orderid", columnNames = {"order_id"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "order_id", nullable = false, unique = true)
    private String orderId;
    private String status;
    private String details;
}
