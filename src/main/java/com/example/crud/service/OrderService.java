package com.example.crud.service;

import com.example.crud.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory Order CRUD service.
 * Uses ArrayList to store orders locally.
 */
@Service
public class OrderService {
    
    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public OrderService() {
        // Initialize with sample data
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders);
    }

    public Optional<Order> findById(Long id) {
        return orders.stream().filter(o -> o.getId().equals(id)).findFirst();
    }

    public Order save(Order order) {
        if (order.getId() == null) {
            order.setId(idGenerator.getAndIncrement());
        }
        orders.removeIf(o -> o.getId().equals(order.getId()));
        orders.add(order);
        return order;
    }

    public boolean deleteById(Long id) {
        return orders.removeIf(o -> o.getId().equals(id));
    }

    public boolean existsById(Long id) {
        return orders.stream().anyMatch(o -> o.getId().equals(id));
    }

    public long count() {
        return orders.size();
    }

    public List<Order> findByUserId(Long userId) {
        return orders.stream()
                .filter(o -> o.getUserId().equals(userId))
                .toList();
    }

    public List<Order> findByStatus(String status) {
        return orders.stream()
                .filter(o -> o.getStatus() != null && o.getStatus().equals(status))
                .toList();
    }
}
