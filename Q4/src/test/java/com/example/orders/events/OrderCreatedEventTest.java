package com.example.orders.events;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class OrderCreatedEventTest {
    @Test
    void containsAllOrderCreationFields() {
        UUID eventId = UUID.randomUUID();
        UUID correlationId = UUID.randomUUID();
        UUID orderId = UUID.randomUUID();
        UUID customerId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("49.99");
        Instant timestamp = Instant.parse("2026-08-26T10:15:30Z");

        OrderCreatedEvent event = new OrderCreatedEvent(eventId, correlationId, orderId, customerId, amount, timestamp);

        assertThat(event.eventId()).isEqualTo(eventId);
        assertThat(event.correlationId()).isEqualTo(correlationId);
        assertThat(event.orderId()).isEqualTo(orderId);
        assertThat(event.customerId()).isEqualTo(customerId);
        assertThat(event.amount()).isEqualByComparingTo(amount);
        assertThat(event.timestamp()).isEqualTo(timestamp);
    }
}
