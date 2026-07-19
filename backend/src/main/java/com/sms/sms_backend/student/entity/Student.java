package com.sms.sms_backend.student.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import com.sms.sms_backend.auth.entity.User;
import com.sms.sms_backend.academic.entity.SchoolGrade;
import com.sms.sms_backend.academic.entity.AcademicTerm;
import jakarta.persistence.OneToOne;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;

@Entity
@Table(name = "Students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "students_seq")
    @SequenceGenerator(name = "students_seq", sequenceName = "seq_students", allocationSize = 1)
    @Column(name = "student_id")
    private Long studentId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grade_id")
    private SchoolGrade grade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_term_id")
    private AcademicTerm currentTerm;

    @Column(name = "enrollment_date")
    private LocalDate enrollmentDate;

    @Column(name = "parent_phone")
    private String parentPhone;

    private String governorate;

    @Column(name = "governorate_code")
    private String governorateCode;

    @Column(name = "academic_year")
    private String academicYear;

    @Column(name = "class_name")
    private String className;

    @Column(name = "father_national_id")
    private String fatherNationalId;

    @Column(name = "mother_national_id")
    private String motherNationalId;

    @Lob
    @Column(name = "photo")
    private String photo;

    @Lob
    @Column(name = "documents_json")
    private String documentsJson;
}
