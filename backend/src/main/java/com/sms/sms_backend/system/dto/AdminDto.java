package com.sms.sms_backend.system.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class AdminDto {
    private Long adminId;
    private Long userId;
    private String department;
}
