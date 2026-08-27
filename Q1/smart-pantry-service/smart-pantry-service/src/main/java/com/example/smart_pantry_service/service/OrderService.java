package com.example.smart_pantry_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.smart_pantry_service.dto.OrderRequest;
import com.example.smart_pantry_service.entity.PantryOrder;
import com.example.smart_pantry_service.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public PantryOrder createOrder(OrderRequest request) {

        if (request.getQuantity() <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }

        PantryOrder order = new PantryOrder(
                request.getCustomerName(),
                request.getItemName(),
                request.getQuantity(),
                request.getTotalPrice()
        );

        return orderRepository.save(order);
    }

    public List<PantryOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    public PantryOrder getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    public PantryOrder updateStatus(
            Long id,
            String status) {

        PantryOrder order = getOrderById(id);

        order.setStatus(status);

        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}