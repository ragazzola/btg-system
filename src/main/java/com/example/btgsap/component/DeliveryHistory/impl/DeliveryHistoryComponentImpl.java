package com.example.btgsap.component.DeliveryHistory.impl;

import com.example.btgsap.component.DeliveryHistory.DeliveryHistoryComponent;
import com.example.btgsap.domain.model.HistoryOrder;
import com.example.btgsap.repository.HistoryOrderRepository;
import org.springframework.stereotype.Component;

@Component
public class DeliveryHistoryComponentImpl implements DeliveryHistoryComponent {

    private final HistoryOrderRepository historyOrderRepository;

    public DeliveryHistoryComponentImpl(HistoryOrderRepository historyOrderRepository) {
        this.historyOrderRepository = historyOrderRepository;
    }

    @Override
    public void recordDeliveryHistory(HistoryOrder order) {
        historyOrderRepository.save(order);
    }
}
