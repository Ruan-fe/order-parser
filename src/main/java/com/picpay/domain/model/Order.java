package com.picpay.domain.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final Long orderId;
    private final String date;
    private final List<Product> products = new ArrayList<>();;
    private BigDecimal total = BigDecimal.ZERO;

    public Order(Long orderId, String date) {
        this.orderId = orderId;
        this.date = date;
    }

    public void addProduct(Product product) {
        products.add(product);
        total = total.add(product.value());
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getDate() {
        return date;
    }

    public List<Product> getProducts() {
        return products;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
