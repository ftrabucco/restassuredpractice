package com.franciscotrabucco.practice.examples.order;

import java.util.concurrent.CompletableFuture;

public class AsyncOrderProcessor {
    private final OrderStatusStore orderStatusStore;

    public AsyncOrderProcessor(OrderStatusStore orderStatusStore) {
        this.orderStatusStore = orderStatusStore;
    }

    public void markAsPaidAsync(String orderId) {
        CompletableFuture.runAsync(() -> {
            sleep(300);
            orderStatusStore.save(orderId, OrderStatus.PAID);
        });
    }

    private void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while simulating async order processing", exception);
        }
    }
}
