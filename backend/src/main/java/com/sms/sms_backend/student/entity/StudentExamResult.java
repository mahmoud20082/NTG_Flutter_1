package com.sms.sms_backend.student.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import com.sms.sms_backend.academic.entity.Exam;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "Student_Exam_Results")
@Data
public class StudentExamResult {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "exam_results_seq")
    @SequenceGenerator(name = "exam_results_seq", sequenceName = "seq_exam_results", allocationSize = 1)
    @Column(name = "result_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id")
    private Exam exam;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    private BigDecimal mark;
}
