package com.sms.sms_backend.academic.service;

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
public class CertificateRequestService {

    private static final String STORAGE_KEY = "certificates";

    private final AppStateService appStateService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public CertificateRequestService(AppStateService appStateService) {
        this.appStateService = appStateService;
    }

    public List<CertificateApiRecord> findAll() {
        return loadAll().stream()
                .sorted(Comparator.comparing(CertificateApiRecord::requestDate).reversed())
                .toList();
    }

    public CertificateApiRecord findById(Long id) {
        return loadAll().stream()
                .filter(item -> Objects.equals(item.id(), id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Certificate not found"));
    }

    public CertificateApiRecord create(CertificateApiRecord request) {
        List<CertificateApiRecord> records = loadAll();
        long nextId = request.id() != null && request.id() > 0
                ? request.id()
                : records.stream().map(CertificateApiRecord::id).filter(Objects::nonNull).mapToLong(Long::longValue).max().orElse(0L) + 1;

        CertificateApiRecord saved = new CertificateApiRecord(
                nextId,
                normalize(request.studentId(), ""),
                normalize(request.type(), "Certificate"),
                normalize(request.status(), "pending"),
                request.requestDate() == null || request.requestDate().isBlank()
                        ? Instant.now().toString()
                        : request.requestDate(),
                String.valueOf(request.content() == null ? "" : request.content()));

        records.add(saved);
        persist(records);
        return saved;
    }

    public CertificateApiRecord update(Long id, CertificateApiRecord request) {
        List<CertificateApiRecord> records = loadAll();
        boolean found = false;
        List<CertificateApiRecord> updated = new ArrayList<>();

        for (CertificateApiRecord record : records) {
            if (!Objects.equals(record.id(), id)) {
                updated.add(record);
                continue;
            }
            found = true;
            updated.add(new CertificateApiRecord(
                    record.id(),
                    request.studentId() != null ? request.studentId() : record.studentId(),
                    request.type() != null ? request.type() : record.type(),
                    request.status() != null ? request.status() : record.status(),
                    request.requestDate() != null ? request.requestDate() : record.requestDate(),
                    request.content() != null ? request.content() : record.content()));
        }

        if (!found) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Certificate not found");
        }

        persist(updated);
        return findById(id);
    }

    public void delete(Long id) {
        List<CertificateApiRecord> records = loadAll();
        List<CertificateApiRecord> remaining = records.stream()
                .filter(record -> !Objects.equals(record.id(), id))
                .toList();
        if (remaining.size() == records.size()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Certificate not found");
        }
        persist(remaining);
    }

    private List<CertificateApiRecord> loadAll() {
        Object raw = appStateService.load(STORAGE_KEY);
        if (raw == null) {
            return new ArrayList<>();
        }
        return objectMapper.convertValue(raw, new TypeReference<>() {
        });
    }

    private void persist(List<CertificateApiRecord> records) {
        appStateService.save(STORAGE_KEY, records);
    }

    private String normalize(String value, String fallback) {
        String trimmed = String.valueOf(value == null ? "" : value).trim();
        return trimmed.isBlank() ? fallback : trimmed;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record CertificateApiRecord(
            Long id,
            String studentId,
            String type,
            String status,
            String requestDate,
            String content) {
    }
}
