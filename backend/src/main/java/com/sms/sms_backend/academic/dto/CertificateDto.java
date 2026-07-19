package com.sms.sms_backend.academic.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class CertificateDto {
    private Long id;
    private Long studentGradeId;
    private String fileUrl;
    private LocalDate issueDate;
    private String certificateType;
}
