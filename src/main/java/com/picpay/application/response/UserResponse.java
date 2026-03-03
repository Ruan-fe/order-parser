package com.picpay.application.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record UserResponse(
        @JsonProperty("user_id") Long userId,
        @JsonProperty("name") String name,
        @JsonProperty("orders") List<OrderResponse> orders
) {
}

