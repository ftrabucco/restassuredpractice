package com.franciscotrabucco.practice.examples.order;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OrderStatusStore {
    private final Map<String, OrderStatus> statuses = new ConcurrentHashMap<>();

    public void save(String orderId, OrderStatus status) {
        statuses.put(orderId, status);
    }

    public OrderStatus findByOrderId(String orderId) {
        return statuses.get(orderId);
    }
}
