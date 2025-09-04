package com.example.test.repository;

import com.example.test.dto.Message;
import com.example.test.enums.MessageEnum;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class MessageRepository {
    // In-memory store (thread-safe)
    private final Map<UUID, Message> store = new ConcurrentHashMap<>();

    // Save or update
    public Message save(Message msg) {
        store.put(msg.getId(), msg);
        return msg;
    }

    // Find by id
    public Optional<Message> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    // Find all
    public List<Message> findAll() {
        return new ArrayList<>(store.values());
    }

    // Find by status
    public List<Message> findByStatus(MessageEnum status) {
        return store.values().stream()
                .filter(m -> m.getStatus() == status)
                .collect(Collectors.toList());
    }

    // Delete by id
    public void delete(UUID id) {
        store.remove(id);
    }

    // Clear all (useful for tests)
    public void clear() {
        store.clear();
    }
}