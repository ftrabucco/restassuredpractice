package com.franciscotrabucco.practice.examples.order;

public interface PaymentClient {
    PaymentResult charge(Order order);
}
