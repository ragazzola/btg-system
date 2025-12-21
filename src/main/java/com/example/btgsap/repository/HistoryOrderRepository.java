package com.example.btgsap.repository;

import com.example.btgsap.domain.model.HistoryOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoryOrderRepository extends JpaRepository<HistoryOrder, Long> {
    List<HistoryOrder> findAllByOrderId(String orderId);
}
