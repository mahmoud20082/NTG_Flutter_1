package com.sms.sms_backend.communication.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class MessageRecipientDto {
    private Long id;
    private Long messageId;
    private Long userId;
    private Boolean read;
    private LocalDateTime readAt;
}
