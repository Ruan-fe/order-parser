package com.picpay.domain.service;


import com.picpay.domain.model.Order;
import com.picpay.domain.model.Product;
import com.picpay.domain.model.User;
import com.picpay.infrastructure.parser.LineParser;
import com.picpay.infrastructure.parser.ParsedLine;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProcessOrderService {

    private final LineParser lineParser;

    public ProcessOrderService(LineParser lineParser) {
        this.lineParser = lineParser;
    }

    public Collection<User> execute(List<String> lines) {
        Map<Long, User> users = new LinkedHashMap<>();

        for (String line : lines) {
            ParsedLine parsedLine = lineParser.getParsedLine(line);

            users.computeIfAbsent(parsedLine.userId(), userId -> new User(userId, parsedLine.name()))
                    .addOrderAndProduct(new Order(parsedLine.orderId(), parsedLine.date()),
                            new Product(parsedLine.productId(), parsedLine.value()));
        }

        return users.values();
    }
}
