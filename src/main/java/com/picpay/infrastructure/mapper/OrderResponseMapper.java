package com.picpay.infrastructure.mapper;

import com.picpay.application.response.OrderResponse;
import com.picpay.application.response.ProductResponse;
import com.picpay.application.response.UserResponse;
import com.picpay.domain.model.Order;
import com.picpay.domain.model.Product;
import com.picpay.domain.model.User;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OrderResponseMapper {

    public static List<UserResponse> map(List<User> users) {

        return users.stream()
                .sorted(Comparator.comparing(User::getUserId))
                .map(user ->
                        new UserResponse(
                                user.getUserId(),
                                user.getName(),
                                user.getOrders().stream()
                                        .sorted(Comparator.comparing(Order::getOrderId))
                                        .map(order ->
                                                new OrderResponse(
                                                        order.getOrderId(),
                                                        order.getTotal().toString(),
                                                        order.getDate(),
                                                        order.getProducts().stream()
                                                                .sorted(Comparator.comparing(Product::productId))
                                                                .map(product ->
                                                                        new ProductResponse(
                                                                                product.productId(),
                                                                                product.value().toString()
                                                                        )
                                                                ).collect(Collectors.toList())
                                                )
                                        ).toList()
                        )
                ).toList();
    }
}