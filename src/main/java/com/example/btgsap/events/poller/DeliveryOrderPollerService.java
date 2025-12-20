package com.example.btgsap.events.poller;

import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.events.producer.impl.EventProducerImpl;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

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
                System.out.println("Polled Delivery Outbox Order: " + order);
                // Here you would add logic to publish the order to a message broker or another service
                eventProducer.publishEvent("meu-topico", "key", order.toString());
                // After publishing, you might want to delete the outbox entry
                deliveryOutboxRepository.delete(order);
            }catch(Exception e){
                System.out.println("Failed to process order: " + order + " due to " + e.getMessage());
            }

        });
        // Implementation for polling delivery orders
    }
}
