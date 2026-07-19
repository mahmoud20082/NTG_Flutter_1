package com.sms.sms_backend.system.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class SystemLogDto {
    private Long id;
    private Long userId;
    private String actionType;
    private String tableName;
    private Long recordId;
    private String oldData;
    private String newData;
    private String description;
    private LocalDateTime createdAt;
}
