package com.example.orders.events;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/** The message contract emitted after an order has been created. */
public record OrderCreatedEvent(
        UUID eventId,
        UUID correlationId,
        UUID orderId,
        UUID customerId,
        BigDecimal amount,
        Instant timestamp
) {
    @JsonCreator
    public OrderCreatedEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("correlationId") UUID correlationId,
            @JsonProperty("orderId") UUID orderId,
            @JsonProperty("customerId") UUID customerId,
            @JsonProperty("amount") BigDecimal amount,
            @JsonProperty("timestamp") Instant timestamp) {
        this.eventId = require(eventId, "eventId");
        this.correlationId = require(correlationId, "correlationId");
        this.orderId = require(orderId, "orderId");
        this.customerId = require(customerId, "customerId");
        this.amount = require(amount, "amount");
        this.timestamp = require(timestamp, "timestamp");
    }

    private static <T> T require(T value, String name) {
        if (value == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
        return value;
    }
}
