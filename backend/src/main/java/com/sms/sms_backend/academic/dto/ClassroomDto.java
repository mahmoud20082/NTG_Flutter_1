package com.sms.sms_backend.academic.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class ClassroomDto {
    private Long id;
    private String roomName;
    private Integer capacity;
    private Integer floor;
}
