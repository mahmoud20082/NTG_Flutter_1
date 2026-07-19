package com.sms.sms_backend.student.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class BadgeTaskDto {
    private Long id;
    private Long adminId;
    private String title;
    private String description;
    private LocalDateTime createdAt;
}
