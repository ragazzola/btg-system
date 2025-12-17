package com.example.btgsap.repository;

import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryOutboxRepository extends JpaRepository<DeliveryOutbox, Long> {

}
