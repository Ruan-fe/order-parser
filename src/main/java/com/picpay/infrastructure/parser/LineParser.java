package com.picpay.infrastructure.parser;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LineParser {

    public ParsedLine getParsedLine(String line) {

        Long userId = Long.parseLong(line.substring(0, 10).trim());
        String name = line.substring(10, 55).trim();
        Long orderId = Long.parseLong(line.substring(55, 65).trim());
        Long productId = Long.parseLong(line.substring(65, 75).trim());
        BigDecimal value = new BigDecimal(line.substring(75, 87).trim());

        String formattedDate = LocalDate
                .parse(line.substring(87, 95),
                        DateTimeFormatter.ofPattern("yyyyMMdd"))
                .toString();

        return new ParsedLine(userId, name, orderId, productId, value, formattedDate);
    }
}