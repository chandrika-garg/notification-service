package com.example.test.service.strategy;

import com.example.test.dto.User;

import java.util.Map;

public class PushSender implements Sender {
    @Override
    public void send(User user, String subject, String body, Map<String, Object> meta) {
        String token = (String) meta.getOrDefault("pushToken", user.getPushToken());
        System.out.println("[PUSH] token=" + token + " | title=" + subject + " | body=" + body);
    }
}
