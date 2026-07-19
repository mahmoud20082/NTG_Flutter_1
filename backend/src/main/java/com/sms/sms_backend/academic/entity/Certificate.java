package com.sms.sms_backend.academic.entity;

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
import com.sms.sms_backend.student.entity.StudentGrade;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "Certificates")
@Data
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "certificates_seq")
    @SequenceGenerator(name = "certificates_seq", sequenceName = "seq_certificates", allocationSize = 1)
    @Column(name = "certificate_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_grade_id")
    private StudentGrade studentGrade;

    @Column(name = "file_url")
    private String fileUrl;

    @Column(name = "issue_date")
    private LocalDate issueDate;

    @Column(name = "certificate_type")
    private String certificateType;
}
