package com.sms.sms_backend.student.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class TodoItemDto {
    private Long id;
    private Long userId;
    private String title;
    private String description;
    private Boolean completed;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
}
