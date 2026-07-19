package com.sms.sms_backend.student.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class StudentExamResultDto {
    private Long id;
    private Long examId;
    private Long studentId;
    private BigDecimal mark;
}
