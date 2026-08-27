package com.example.orders.events;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record OrderCreatedEvent(
        UUID eventId,
        UUID correlationId,
        UUID orderId,
        UUID customerId,
        BigDecimal amount,
        Instant timestamp
) {
}
