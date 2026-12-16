package dev.learning.spring.phase01.service;

import java.util.List;

import dev.learning.spring.phase01.dto.Order;

public interface OrderService {
    List<Order> getOrders();
    Order getOrderById(String id);
    Order createOrder(Order order);
    Order updateOrder(Order order);
    void deleteOrder(String id);
}
