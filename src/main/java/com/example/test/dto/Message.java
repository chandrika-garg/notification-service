package com.example.test.dto;

import com.example.test.enums.Channel;
import com.example.test.enums.MessageEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Message {
    private UUID id;
    private User user;
    private Channel channel;
    private Template template;
    private MessageEnum status;
    private Instant sendAt;
    private Instant createdAt;
    private Instant updatedAt;

    public Message(User user, Channel channel, Template template, Instant now) {
        this.id = UUID.randomUUID();
        this.user = user;
        this.channel = channel;
        this.template = template;
        this.status = MessageEnum.QUEUED;
        this.sendAt = now;
        this.createdAt = now;
        this.updatedAt = now;
    }
}
