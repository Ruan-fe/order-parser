package com.picpay.application.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ProductResponse(
        @JsonProperty("product_id") Long productId,
        @JsonProperty("value") String value
) {
}
