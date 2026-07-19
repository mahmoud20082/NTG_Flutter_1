package com.sms.sms_backend.communication.service;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sms.sms_backend.core.service.AppStateService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Service
public class InboxMessageService {

    private static final String STORAGE_KEY = "inbox_messages";

    private final AppStateService appStateService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public InboxMessageService(AppStateService appStateService) {
        this.appStateService = appStateService;
    }

    public List<MessageApiRecord> findAll() {
        return loadAll().stream()
                .sorted(Comparator.comparing(MessageApiRecord::createdAt).reversed())
                .toList();
    }

    public MessageApiRecord findById(Long id) {
        return loadAll().stream()
                .filter(message -> Objects.equals(message.id(), id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Message not found"));
    }

    public MessageApiRecord create(MessageApiRecord request) {
        List<MessageApiRecord> messages = loadAll();
        long nextId = messages.stream()
                .map(MessageApiRecord::id)
                .filter(Objects::nonNull)
                .mapToLong(Long::longValue)
                .max()
                .orElse(0L) + 1;

        MessageApiRecord saved = new MessageApiRecord(
                nextId,
                normalize(request.recipient(), "all"),
                normalize(request.sender(), "system"),
                normalize(request.title(), "Message"),
                String.valueOf(request.body() == null ? "" : request.body()),
                request.description() != null ? normalize(request.description(), "") : "",
                normalize(request.category(), "message"),
                request.createdAt() == null || request.createdAt().isBlank()
                        ? Instant.now().toString()
                        : request.createdAt());

        messages.add(saved);
        persist(messages);
        return saved;
    }

    public MessageApiRecord update(Long id, MessageApiRecord request) {
        List<MessageApiRecord> messages = loadAll();
        boolean found = false;
        List<MessageApiRecord> updated = new ArrayList<>();

        for (MessageApiRecord message : messages) {
            if (!Objects.equals(message.id(), id)) {
                updated.add(message);
                continue;
            }
            found = true;
            updated.add(new MessageApiRecord(
                    message.id(),
                    request.recipient() != null ? normalize(request.recipient(), message.recipient()) : message.recipient(),
                    request.sender() != null ? normalize(request.sender(), message.sender()) : message.sender(),
                    request.title() != null ? normalize(request.title(), message.title()) : message.title(),
                    request.body() != null ? request.body() : message.body(),
                    request.description() != null ? normalize(request.description(), message.description()) : message.description(),
                    request.category() != null ? normalize(request.category(), message.category()) : message.category(),
                    message.createdAt()));
        }

        if (!found) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Message not found");
        }

        persist(updated);
        return findById(id);
    }

    public void delete(Long id) {
        List<MessageApiRecord> messages = loadAll();
        List<MessageApiRecord> remaining = messages.stream()
                .filter(message -> !Objects.equals(message.id(), id))
                .toList();
        if (remaining.size() == messages.size()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Message not found");
        }
        persist(remaining);
    }

    private List<MessageApiRecord> loadAll() {
        Object raw = appStateService.load(STORAGE_KEY);
        if (raw == null) {
            return new ArrayList<>();
        }
        return objectMapper.convertValue(raw, new TypeReference<>() {
        });
    }

    private void persist(List<MessageApiRecord> messages) {
        appStateService.save(STORAGE_KEY, messages);
    }

    private String normalize(String value, String fallback) {
        String trimmed = String.valueOf(value == null ? "" : value).trim();
        return trimmed.isBlank() ? fallback : trimmed;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record MessageApiRecord(
            Long id,
            String recipient,
            String sender,
            String title,
            String body,
            String description,
            String category,
            String createdAt) {
    }
}
