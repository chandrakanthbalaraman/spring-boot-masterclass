package dev.learning.spring.phase02.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import dev.learning.spring.phase02.dto.Order;
import dev.learning.spring.phase02.repository.OrderRepository;
import dev.learning.spring.phase02.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<Order> getOrders() {
        return orderRepository.getOrders();
    }

    @Override
    public Order getOrderById(String id) {
        return orderRepository.getOrderById(id);
    }

    @Override
    public Order createOrder(Order order) {
        order = new Order(
            UUID.randomUUID().toString(), 
            order.name(), 
            order.description(), 
            order.price(), 
            LocalDateTime.now(), 
            null
        );
        return orderRepository.createOrder(order);
    }

    @Override
    public Order updateOrder(Order order) {
        order = new Order(
            order.id(), 
            order.name(), 
            order.description(), 
            order.price(), 
            order.createdAt(), 
            LocalDateTime.now()
        );
        return orderRepository.updateOrder(order);
    }

    @Override
    public void deleteOrder(String id) {
        orderRepository.deleteOrder(id);
    }
}
