package com.sms.sms_backend.auth.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import com.sms.sms_backend.auth.entity.RoleName;

import lombok.Data;


import java.math.BigDecimal;


@Data
public class RoleDto {
    private Long id;
    private RoleName name;
    private String description;
}
