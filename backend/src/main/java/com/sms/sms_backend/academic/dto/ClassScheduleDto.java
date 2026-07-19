package com.sms.sms_backend.academic.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class ClassScheduleDto {
    private Long id;
    private Long offeringId;
    private Long dayId;
    private Long classroomId;
    private Integer periodNumber;
}
