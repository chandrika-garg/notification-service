package com.example.test.service;

import com.example.test.dto.Template;
import com.example.test.dto.User;
import com.example.test.service.strategy.Sender;

import java.util.Map;

public class NotificationService {
    private final SenderFactory factory = new SenderFactory();

    public void send(User user, Template template, Map<String, Object> meta) {
        Sender sender = factory.forChannel(template.getChannel());
        sender.send(user, template.getSubject(), template.getBody(), meta == null ? Map.of() : meta);
    }
}
/**
 * The Facade design pattern says:
    The Facade belongs to the Structural design patterns category.
    Instead of the client dealing with multiple classes and understanding their details,
    the Facade gives one entry point to perform the operation.
    The Facade internally coordinates calls to the correct subsystem components.

 In our code
    Subsystems: `EmailSender`, `SmsSender`, `PushSender`, and `SenderFactory`
    Facade: `NotificationService` — hides all details of how to pick the sender,
    pass the correct data, and send the notification.


 When you call: svc.send(user, template); You don’t care:
    How the channel is selected.
    Which `Sender` is used.
    How the send method is called.
    The Facade makes it **easy and consistent** for the caller.
 **/