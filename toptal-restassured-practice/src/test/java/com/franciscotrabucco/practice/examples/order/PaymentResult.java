package com.franciscotrabucco.practice.examples.order;

public record PaymentResult(
        String paymentId,
        PaymentStatus status
) {
}
