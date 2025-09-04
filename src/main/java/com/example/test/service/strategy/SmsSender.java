package com.example.test.service.strategy;

import com.example.test.dto.User;

import java.util.Map;

public class SmsSender implements Sender {
    @Override
    public void send(User user, String subject, String body, Map<String, Object> meta) {
        String to = (String) meta.getOrDefault("phone", user.getPhone());
        System.out.println("[SMS] to=" + to + " | body=" + body);
    }
}