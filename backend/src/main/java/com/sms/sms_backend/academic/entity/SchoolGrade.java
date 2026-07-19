package com.sms.sms_backend.academic.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "School_Grades")
@Data
public class SchoolGrade {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "school_grades_seq")
    @SequenceGenerator(name = "school_grades_seq", sequenceName = "seq_school_grades", allocationSize = 1)
    @Column(name = "grade_id")
    private Long id;

    @Column(name = "grade_name")
    private String gradeName;

    private String description;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}
