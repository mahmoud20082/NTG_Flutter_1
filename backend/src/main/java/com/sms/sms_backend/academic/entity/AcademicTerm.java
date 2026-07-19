package com.sms.sms_backend.academic.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Academic_Terms")
@Data
public class AcademicTerm {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "terms_seq")
    @SequenceGenerator(name = "terms_seq", sequenceName = "seq_terms", allocationSize = 1)
    @Column(name = "term_id")
    private Long id;

    @Column(name = "academic_year")
    private String academicYear;

    @Column(name = "semester_name")
    private String semesterName;

    private String status;
}
