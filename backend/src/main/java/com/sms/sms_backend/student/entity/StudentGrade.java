package com.sms.sms_backend.student.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import com.sms.sms_backend.academic.entity.SubjectOffering;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Student_Grades")
@Data
public class StudentGrade {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_grades_seq")
    @SequenceGenerator(name = "student_grades_seq", sequenceName = "seq_student_grades", allocationSize = 1)
    @Column(name = "student_grade_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offering_id")
    private SubjectOffering offering;

    @Column(name = "mark_grade")
    private BigDecimal markGrade;

    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}
