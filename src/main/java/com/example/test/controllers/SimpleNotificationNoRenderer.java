package com.example.test.controllers;

import com.example.test.dto.Template;
import com.example.test.dto.User;
import com.example.test.enums.Channel;
import com.example.test.service.NotificationService;

import java.util.Map;

public class SimpleNotificationNoRenderer {
    public static void main(String[] args) {
        User user = new User("Rishabh", "rishabh@example.com", "+919999000001", "push_tok_123");

        Template email = new Template(Channel.EMAIL, "Hello Rishabh", "Welcome to our service!");
        Template sms   = new Template(Channel.SMS,   "", "Hi Rishabh, thanks for joining!");
        Template push  = new Template(Channel.PUSH,  "New message", "Hello Rishabh, you have a new message!");

        NotificationService svc = new NotificationService();

        svc.send(user, email, null); // Email
        svc.send(user, sms, Map.of("phone", "+911234567890"));
        svc.send(user, push, Map.of("pushToken", "push_tok_override"));
    }
}