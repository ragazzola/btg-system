package com.example.btgsap.repository;

import com.example.btgsap.domain.model.HistoryOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryOrderRepository extends JpaRepository<HistoryOrder, Long> {
}
