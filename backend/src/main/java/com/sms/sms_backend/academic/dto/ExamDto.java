package com.sms.sms_backend.academic.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class ExamDto {
    private Long id;
    private Long offeringId;
    private String examName;
    private LocalDate examDate;
    private BigDecimal totalMarks;
}
