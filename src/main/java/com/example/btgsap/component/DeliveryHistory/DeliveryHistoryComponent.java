package com.example.btgsap.component.DeliveryHistory;

import com.example.btgsap.domain.model.HistoryOrder;

public interface DeliveryHistoryComponent {
    void recordDeliveryHistory(HistoryOrder order);
}
