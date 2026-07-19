package com.sms.sms_backend.student.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class StudentGradeDto {
    private Long id;
    private Long studentId;
    private Long offeringId;
    private BigDecimal markGrade;
    private String status;
    private LocalDateTime createdAt;
}
