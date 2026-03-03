package com.picpay.domain.model;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class User {
    private final Long userId;
    private final String name;
    private final Map<Long, Order> orders = new LinkedHashMap<>();

    public User(Long userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public void addOrderAndProduct(Order order, Product product) {
        orders.computeIfAbsent(order.getOrderId(), orderId -> new Order(orderId, order.getDate())).addProduct(product);
    }

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public Collection<Order> getOrders() {
        return orders.values();
    }
}
