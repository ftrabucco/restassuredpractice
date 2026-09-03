package com.franciscotrabucco.practice.examples.order;

public class OrderService {
    private final PaymentClient paymentClient;
    private final NotificationClient notificationClient;

    public OrderService(PaymentClient paymentClient, NotificationClient notificationClient) {
        this.paymentClient = paymentClient;
        this.notificationClient = notificationClient;
    }

    public PaymentResult pay(Order order) {
        PaymentResult result = paymentClient.charge(order);

        if (result.status() == PaymentStatus.APPROVED) {
            notificationClient.sendPaymentApprovedNotification(order);
        }

        return result;
    }
}
