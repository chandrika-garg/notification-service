package com.example.test.service.strategy;

import com.example.test.dto.User;

import java.util.Map;

public interface Sender {
    void send(User user, String subject, String body, Map<String, Object> meta);
}
