package com.picpay.application.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record OrderResponse(
        @JsonProperty("order_id") Long orderId,
        @JsonProperty("total") String total,
        @JsonProperty("date") String date,
        @JsonProperty("products") List<ProductResponse> products
) {
}
