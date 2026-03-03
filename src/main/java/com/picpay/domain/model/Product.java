package com.picpay.domain.model;

import java.math.BigDecimal;

public record Product(
        Long productId,
        BigDecimal value
) {
}

