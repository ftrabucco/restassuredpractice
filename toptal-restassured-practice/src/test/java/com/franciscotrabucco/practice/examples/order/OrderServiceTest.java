package com.franciscotrabucco.practice.examples.order;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Duration;

import static org.awaitility.Awaitility.await;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@Epic("REST Assured Practice")
@Feature("Mocks vs Stubs")
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    @Mock
    private PaymentClient paymentClient;

    @Mock
    private NotificationClient notificationClient;

    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldChargePaymentAndNotifyWhenPaymentIsApproved() {
        Order order = new Order("order-123", BigDecimal.valueOf(100));
        PaymentResult approvedPayment = new PaymentResult("pay-123", PaymentStatus.APPROVED);

        when(paymentClient.charge(order)).thenReturn(approvedPayment);

        PaymentResult result = orderService.pay(order);

        assertThat(result).isEqualTo(approvedPayment);
        verify(paymentClient).charge(order);
        verify(notificationClient).sendPaymentApprovedNotification(order);
    }

    @Test
    void shouldChargePaymentButNotNotifyWhenPaymentIsDeclined() {
        Order order = new Order("order-456", BigDecimal.valueOf(250));
        PaymentResult declinedPayment = new PaymentResult("pay-456", PaymentStatus.DECLINED);

        when(paymentClient.charge(order)).thenReturn(declinedPayment);

        PaymentResult result = orderService.pay(order);

        assertThat(result).isEqualTo(declinedPayment);
        verify(paymentClient).charge(order);
        verify(notificationClient, never()).sendPaymentApprovedNotification(order);
    }

    @Test
    void shouldWaitUntilAsyncOrderStatusBecomesPaid() {
        OrderStatusStore orderStatusStore = new OrderStatusStore();
        AsyncOrderProcessor asyncOrderProcessor = new AsyncOrderProcessor(orderStatusStore);
        String orderId = "order-789";

        orderStatusStore.save(orderId, OrderStatus.CREATED);
        asyncOrderProcessor.markAsPaidAsync(orderId);

        await()
                .atMost(Duration.ofSeconds(2))
                .pollInterval(Duration.ofMillis(100))
                .untilAsserted(() ->
                        assertThat(orderStatusStore.findByOrderId(orderId)).isEqualTo(OrderStatus.PAID)
                );
    }
}
