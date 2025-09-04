package com.example.test.service;

import com.example.test.dto.Message;
import com.example.test.dto.Template;
import com.example.test.dto.User;
import com.example.test.enums.MessageEnum;
import com.example.test.repository.MessageRepository;
import com.example.test.service.strategy.Sender;

import java.time.Instant;
import java.util.Collections;
import java.util.Map;

public class NotificationService {
    private final SenderFactory factory = new SenderFactory();
    private final MessageRepository repo = new MessageRepository();

    public void send(User user, Template template, Map<String, Object> meta) {

        // 1) Create & persist QUEUED record BEFORE attempting the send
        Message msg = new Message(user, template.getChannel(), template, Instant.now());
        repo.save(msg);

        // 2) Safe meta for Java 8 (no Map.of)
        Map<String, Object> safeMeta = (meta == null) ? Collections.<String, Object>emptyMap() : meta;

        try {
            // 3) Single send attempt
            Sender sender = factory.forChannel(template.getChannel());
            sender.send(user, template.getSubject(), template.getBody(), safeMeta);

            // 4) Mark success
            msg.setStatus(MessageEnum.SUCCESS);
        } catch (Exception e) {
            // 5) Mark failure
            msg.setStatus(MessageEnum.FAILED);
        } finally {
            // 6) Stamp & persist final state
            msg.setUpdatedAt(Instant.now());
            repo.save(msg);
        }

        // (Optional) debug view
        showAllMessages();
    }


    public void showAllMessages() {
        repo.findAll().forEach(System.out::println);
    }

    public void showQueuedMessages() {
        repo.findByStatus(MessageEnum.QUEUED).forEach(System.out::println);
    }
}
/**
 * The Facade design pattern says:
 * The Facade belongs to the Structural design patterns category.
 * Instead of the client dealing with multiple classes and understanding their details,
 * the Facade gives one entry point to perform the operation.
 * The Facade internally coordinates calls to the correct subsystem components.
 * <p>
 * In our code
 * Subsystems: `EmailSender`, `SmsSender`, `PushSender`, and `SenderFactory`
 * Facade: `NotificationService` — hides all details of how to pick the sender,
 * pass the correct data, and send the notification.
 * <p>
 * <p>
 * When you call: svc.send(user, template); You don’t care:
 * How the channel is selected.
 * Which `Sender` is used.
 * How the send method is called.
 * The Facade makes it **easy and consistent** for the caller.
 **/