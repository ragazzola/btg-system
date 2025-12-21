package com.example.btgsap.repository;

import com.example.btgsap.domain.model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    Delivery findByOrderId(String orderId);
    List<Delivery> findAllByStatus(String status);
}