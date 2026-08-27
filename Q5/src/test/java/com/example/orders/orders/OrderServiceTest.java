package com.example.orders.orders;

import com.example.orders.events.RabbitMqConfig;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class OrderServiceTest {
    @Test
    void savesOrderBeforePublishingCreatedEvent() {
        OrderRepository repository = mock(OrderRepository.class);
        RabbitTemplate rabbitTemplate = mock(RabbitTemplate.class);
        Clock clock = Clock.fixed(Instant.parse("2026-08-26T10:15:30Z"), ZoneOffset.UTC);
        Order order = new Order(UUID.randomUUID(), UUID.randomUUID(), new BigDecimal("25.50"));
        UUID correlationId = UUID.randomUUID();
        org.mockito.Mockito.when(repository.save(org.mockito.ArgumentMatchers.any(Order.class))).thenReturn(order);

        Order result = new OrderService(repository, rabbitTemplate, clock)
                .createOrder(new CreateOrderRequest(order.customerId(), order.amount()), correlationId);

        assertThat(result).isEqualTo(order);
        InOrder orderOfOperations = inOrder(repository, rabbitTemplate);
        orderOfOperations.verify(repository).save(org.mockito.ArgumentMatchers.any(Order.class));
        orderOfOperations.verify(rabbitTemplate).convertAndSend(
                org.mockito.ArgumentMatchers.eq(RabbitMqConfig.ORDER_EVENTS_EXCHANGE),
                org.mockito.ArgumentMatchers.eq(RabbitMqConfig.ORDER_CREATED_ROUTING_KEY),
                (Object) org.mockito.ArgumentMatchers.argThat(message ->
                        message instanceof com.example.orders.events.OrderCreatedEvent event
                                && event.orderId().equals(order.id())
                                && event.correlationId().equals(correlationId)
                                && event.timestamp().equals(clock.instant())));
        verify(rabbitTemplate).convertAndSend(
                org.mockito.ArgumentMatchers.eq(RabbitMqConfig.ORDER_EVENTS_EXCHANGE),
                org.mockito.ArgumentMatchers.eq(RabbitMqConfig.ORDER_CREATED_ROUTING_KEY),
                (Object) org.mockito.ArgumentMatchers.any());
    }
}
