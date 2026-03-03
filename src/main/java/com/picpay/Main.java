package com.picpay;

import com.picpay.application.OrderProcessor;

import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            throw new IllegalArgumentException(
                    "Please provide input file path."
            );
        }

        Path path = Path.of(args[0]);

        OrderProcessor orderProcessor = new OrderProcessor();
        String orderProcessed = orderProcessor.process(path);
        System.out.println(orderProcessed);
    }
}