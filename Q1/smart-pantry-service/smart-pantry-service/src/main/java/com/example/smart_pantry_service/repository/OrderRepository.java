package com.example.smart_pantry_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_pantry_service.entity.PantryOrder;

public interface OrderRepository
        extends JpaRepository<PantryOrder, Long> {
}