package com.example.btgsap.events.poller;

import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.events.producer.impl.EventProducerImpl;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
@EnableScheduling
public class DeliveryOrderPollerService {

    private final DeliveryOutboxRepository deliveryOutboxRepository;
    private final EventProducerImpl eventProducer;

    public DeliveryOrderPollerService(DeliveryOutboxRepository deliveryOutboxRepository, EventProducerImpl eventProducer) {
        this.deliveryOutboxRepository = deliveryOutboxRepository;
        this.eventProducer = eventProducer;
    }

    @Scheduled(fixedRate = 5000)
    void pollAndPublishOrders() {

        List<DeliveryOutbox> orders = deliveryOutboxRepository.findAll();
        orders.forEach(order -> {
            try{
                log.info("Order processed by outbox: " + order);
                eventProducer.publishEvent("create-order-topic", order.toString());
                // After publishing, you might want to delete the outbox entry
                deliveryOutboxRepository.delete(order);
            }catch(Exception e){
                log.info("Failed to process order: " + order + " due to " + e.getMessage());
            }

        });
    }
}
