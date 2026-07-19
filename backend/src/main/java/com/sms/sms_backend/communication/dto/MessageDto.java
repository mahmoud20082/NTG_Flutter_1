package com.sms.sms_backend.communication.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class MessageDto {
    private Long id;
    private Long senderId;
    private String title;
    private String content;
    private String messageType;
    private String adminResponse;
    private LocalDateTime createdAt;
}
