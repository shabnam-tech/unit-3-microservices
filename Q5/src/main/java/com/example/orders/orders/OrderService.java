package com.example.orders.orders;

import com.example.orders.events.OrderCreatedEvent;
import com.example.orders.events.RabbitMqConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final RabbitTemplate rabbitTemplate;
    private final Clock clock;

    @Autowired
    public OrderService(OrderRepository orderRepository, RabbitTemplate rabbitTemplate) {
        this(orderRepository, rabbitTemplate, Clock.systemUTC());
    }

    OrderService(OrderRepository orderRepository, RabbitTemplate rabbitTemplate, Clock clock) {
        this.orderRepository = orderRepository;
        this.rabbitTemplate = rabbitTemplate;
        this.clock = clock;
    }

    public Order createOrder(CreateOrderRequest request, UUID correlationId) {
        Order order = new Order(UUID.randomUUID(), request.customerId(), request.amount());
        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent(
                UUID.randomUUID(),
                correlationId == null ? UUID.randomUUID() : correlationId,
                savedOrder.id(),
                savedOrder.customerId(),
                savedOrder.amount(),
                Instant.now(clock));
        rabbitTemplate.convertAndSend(
                RabbitMqConfig.ORDER_EVENTS_EXCHANGE,
                RabbitMqConfig.ORDER_CREATED_ROUTING_KEY,
                event);
        return savedOrder;
    }
}
