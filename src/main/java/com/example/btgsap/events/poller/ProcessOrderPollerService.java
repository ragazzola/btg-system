package com.example.btgsap.events.poller;

import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.events.producer.impl.EventProducerImpl;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import com.example.btgsap.repository.DeliveryRepository;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@EnableScheduling
public class ProcessOrderPollerService {

    private final DeliveryRepository deliveryRepository;
    private final EventProducerImpl eventProducer;

    public ProcessOrderPollerService(DeliveryRepository deliveryRepository, EventProducerImpl eventProducer) {
        this.deliveryRepository = deliveryRepository;
        this.eventProducer = eventProducer;
    }

    @Scheduled(fixedRate = 5000)
    void pollAndPublishOrdersToProcess() {

        List<Delivery> orders = deliveryRepository.findAllByStatus(String.valueOf(DeliveryStatus.CREATED));
        orders.addAll(deliveryRepository.findAllByStatus(String.valueOf(DeliveryStatus.IN_TRANSIT)));
        orders.forEach(order -> {
            try{
                if(order.getStatus().equals(String.valueOf(DeliveryStatus.CREATED))){
                    order.setStatus(String.valueOf(DeliveryStatus.IN_TRANSIT));
                } else if(order.getStatus().equals(String.valueOf(DeliveryStatus.IN_TRANSIT))){
                    order.setStatus(String.valueOf(DeliveryStatus.DELIVERED));
                }
                System.out.println("Polled Delivery Outbox Order: " + order);
                // Here you would add logic to publish the order to a message broker or another service
                eventProducer.publishEvent("process-order-topic", order.toString());
                // After publishing, you might want to delete the outbox entry
            }catch(Exception e){
                System.out.println("Failed to process order: " + order + " due to " + e.getMessage());
            }

        });
    }
}
