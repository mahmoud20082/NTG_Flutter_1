package com.sms.sms_backend.student.service;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.sms.sms_backend.auth.entity.User;
import com.sms.sms_backend.auth.repository.UserRepository;
import com.sms.sms_backend.student.entity.TodoItem;
import com.sms.sms_backend.student.repository.TodoItemRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
public class TodoItemService {

    private final TodoItemRepository todoItemRepository;
    private final UserRepository userRepository;

    public TodoItemService(TodoItemRepository todoItemRepository, UserRepository userRepository) {
        this.todoItemRepository = todoItemRepository;
        this.userRepository = userRepository;
    }

    public List<TodoApiRecord> findAll() {
        return todoItemRepository.findAll().stream().map(this::toApiRecord).toList();
    }

    public TodoApiRecord findById(Long id) {
        TodoItem item = todoItemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
        return toApiRecord(item);
    }

    public TodoApiRecord create(TodoApiRecord request) {
        TodoItem item = new TodoItem();
        item.setTitle(normalize(request.title()));
        item.setCompleted(Boolean.TRUE.equals(request.done()));
        item.setDueDate(parseDueDate(request.dueDate()));
        item.setUser(resolveUser(request.studentId()));
        return toApiRecord(todoItemRepository.save(item));
    }

    public TodoApiRecord update(Long id, TodoApiRecord request) {
        TodoItem item = todoItemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
        if (request.title() != null) {
            item.setTitle(normalize(request.title()));
        }
        if (request.done() != null) {
            item.setCompleted(request.done());
        }
        if (request.dueDate() != null) {
            item.setDueDate(parseDueDate(request.dueDate()));
        }
        if (request.studentId() != null && !request.studentId().isBlank() && !"all".equalsIgnoreCase(request.studentId())) {
            item.setUser(resolveUser(request.studentId()));
        }
        return toApiRecord(todoItemRepository.save(item));
    }

    public void delete(Long id) {
        if (!todoItemRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found");
        }
        todoItemRepository.deleteById(id);
    }

    private TodoApiRecord toApiRecord(TodoItem item) {
        String studentId = "all";
        if (item.getUser() != null && item.getUser().getUsername() != null) {
            studentId = item.getUser().getUsername();
        }
        return new TodoApiRecord(
                item.getId(),
                studentId,
                item.getTitle(),
                item.getDueDate() == null ? "" : item.getDueDate().toLocalDate().toString(),
                Boolean.TRUE.equals(item.getCompleted()));
    }

    private User resolveUser(String studentId) {
        if (studentId == null || studentId.isBlank() || "all".equalsIgnoreCase(studentId)) {
            return null;
        }
        return userRepository.findByUsernameIgnoreCase(studentId.trim())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student account not found"));
    }

    private LocalDateTime parseDueDate(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.length() == 10) {
            return LocalDate.parse(trimmed).atTime(LocalTime.MIN);
        }
        return LocalDateTime.parse(trimmed);
    }

    private String normalize(String value) {
        String trimmed = String.valueOf(value == null ? "" : value).trim();
        if (trimmed.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Title is required");
        }
        return trimmed;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record TodoApiRecord(
            Long id,
            String studentId,
            String title,
            String dueDate,
            Boolean done) {
    }
}
