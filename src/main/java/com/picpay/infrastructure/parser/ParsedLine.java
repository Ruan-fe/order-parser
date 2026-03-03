package com.picpay.infrastructure.parser;

import java.math.BigDecimal;

public record ParsedLine(
    Long userId,
    String name,
    Long orderId,
    Long productId,
    BigDecimal value,
    String date
) {}
