package com.sms.sms_backend.academic.dto;

import lombok.Data;

@Data
public class SimpleScheduleDto {
    private Long id;
    private String className;
    private String day;
    private String time;
    private String subject;
    private String teacher;
}
