package com.picpay.application;

import com.picpay.application.response.UserResponse;
import com.picpay.domain.model.User;
import com.picpay.domain.service.ProcessOrderService;
import com.picpay.infrastructure.json.JsonOutputGenerator;
import com.picpay.infrastructure.mapper.OrderResponseMapper;
import com.picpay.infrastructure.parser.LineParser;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class OrderProcessor {
    public String process(Path path) {
        try {
            List<String> lines = Files.readAllLines(path);
            LineParser lineParser = new LineParser();
            ProcessOrderService processOrderService = new ProcessOrderService(lineParser);

            List<User> users = new ArrayList<>(processOrderService.execute(lines));

            List<UserResponse> response = OrderResponseMapper.map(users);

            return JsonOutputGenerator.generate(response);
        } catch (Exception e) {
            throw new RuntimeException("Error processing file", e);
        }
    }
}
