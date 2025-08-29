package com.example.test.service.strategy;

import com.example.test.dto.User;

import java.util.Map;

public class EmailSender implements Sender {
    @Override
    public void send(User user, String subject, String body, Map<String, Object> meta) {
        String to = (String) meta.getOrDefault("email", user.getEmail());
        System.out.println("[EMAIL] to=" + to + " | subject=" + subject + " | body=" + body);
    }
}

/**
 Strategy pattern (Behavioral)
     Define a family of algorithms (or behaviors),
     put each in its own class, and make them interchangeable at runtime.

 In our code:
    We have one `Sender` interface (common contract).
    EmailSender`, `SmsSender`, `PushSender` are **different strategies** for sending notifications.
    At runtime, we pick the right strategy based on the channel.

 Why we used it:
    Allows us to add a new channel (e.g., WhatsAppSender)
    without changing existing code
    just create a new strategy class.
    Keeps each sending logic isolated and easier to maintain.
 */