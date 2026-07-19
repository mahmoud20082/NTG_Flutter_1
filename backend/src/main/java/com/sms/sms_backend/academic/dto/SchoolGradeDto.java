package com.sms.sms_backend.academic.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class SchoolGradeDto {
    private Long id;
    private String gradeName;
    private String description;
    private LocalDateTime createdAt;
}
