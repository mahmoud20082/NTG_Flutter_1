package com.sms.sms_backend.academic.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "student_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id")
    private String studentId;

    private String type;

    private String subject;

    @Column(columnDefinition = "TEXT")
    private String message;

    private String status;

    @Column(columnDefinition = "TEXT")
    private String reply;

    @Column(name = "created_at")
    private String createdAt;
}
