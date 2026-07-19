package com.sms.sms_backend.academic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDto {
    private Object id; // To match frontend `number | string`
    private String studentId;
    private String type;
    private String subject;
    private String message;
    private String status;
    private String reply;
    private String createdAt;
}
