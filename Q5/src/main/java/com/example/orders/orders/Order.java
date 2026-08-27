package com.example.orders.orders;

import java.math.BigDecimal;
import java.util.UUID;

public record Order(UUID id, UUID customerId, BigDecimal amount) {
}
