package com.example.btgsap.events.poller;

import com.example.btgsap.domain.enums.DeliveryStatus;
import com.example.btgsap.domain.model.Delivery;
import com.example.btgsap.domain.model.outbox.DeliveryOutbox;
import com.example.btgsap.events.producer.impl.EventProducerImpl;
import com.example.btgsap.repository.DeliveryOutboxRepository;
import com.example.btgsap.repository.DeliveryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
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
                log.info("Order to be processed and change status: " + order);
                eventProducer.publishEvent("process-order-topic", order.toString());
            }catch(Exception e){
                log.info("Failed to process order: " + order + " due to " + e.getMessage());
            }

        });
    }
}
