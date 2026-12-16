package dev.learning.spring.phase01.repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import org.springframework.stereotype.Repository;

import dev.learning.spring.phase01.dto.Order;
import dev.learning.spring.phase01.exception.OrderNotFoundException;

/**
 * OrderRepository
 */
@Repository
public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public List<Order> getOrders() {
        return orders;
    }

    public Order getOrderById(String id) {
        return orders.stream()
        .filter(order -> order.id().equals(id))
        .findFirst()
        .orElseThrow(() -> new OrderNotFoundException(id));
    }

    public Order createOrder(Order order) {
        orders.add(order);
        return order;
    }

    public Order updateOrder(Order order) {
        int index = IntStream.range(0, orders.size())
            .filter(i -> orders.get(i).id().equals(order.id()))
            .findFirst()
            .orElseThrow(() -> new OrderNotFoundException(order.id()));

        Order existingOrder = orders.get(index);
        Order updatedOrder = new Order(
            existingOrder.id(),
            order.name(),
            order.description(),
            order.price(),
            existingOrder.createdAt(),
            LocalDateTime.now()
        );
        orders.set(index, updatedOrder);
        return updatedOrder;
    }

    public void deleteOrder(String id) {
        int index = IntStream.range(0, orders.size())
            .filter(i -> orders.get(i).id().equals(id))
            .findFirst()
            .orElseThrow(() -> new OrderNotFoundException(id));
        orders.remove(index);
    }

}
