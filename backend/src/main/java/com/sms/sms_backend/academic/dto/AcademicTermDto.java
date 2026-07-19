package com.sms.sms_backend.academic.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class AcademicTermDto {
    private Long id;
    private String academicYear;
    private String semesterName;
    private String status;
}
