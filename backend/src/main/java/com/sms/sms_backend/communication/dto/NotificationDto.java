package com.sms.sms_backend.communication.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class NotificationDto {
    private Long id;
    private Long userId;
    private String title;
    private String message;
    private Boolean read;
    private LocalDateTime createdAt;
}
