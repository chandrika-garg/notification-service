package com.example.test.service;

import com.example.test.enums.Channel;
import com.example.test.service.strategy.EmailSender;
import com.example.test.service.strategy.PushSender;
import com.example.test.service.strategy.Sender;
import com.example.test.service.strategy.SmsSender;

class SenderFactory {
    private final Sender email = new EmailSender();
    private final Sender sms = new SmsSender();
    private final Sender push = new PushSender();

    public Sender forChannel(Channel ch) {
        return switch (ch) {
            case EMAIL -> email;
            case SMS -> sms;
            case PUSH -> push;
        };
    }
}


/**
 * Definition:
 * A Factory is an object that decides which concrete implementation
 * to create and return, hiding the creation logic from the client.
 * <p>
 * In our code:**
 * SenderFactory has a method `forChannel(Channel ch)`
 * that returns the right `Sender` implementation.
 * The client (`NotificationService`) doesn’t `new EmailSender()
 * or new SmsSender() — it just asks the factory.
 * <p>
 * Why we used it:**
 * Centralizes creation logic for senders in one place.
 * If we change how a sender is created
 * (e.g., add dependencies, configuration), we only update the factory, not everywhere it’s used.
 */