package com.sms.sms_backend.student.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class StudentParentDto {
    private Long id;
    private Long studentId;
    private Long parentId;
    private String relation;
}
