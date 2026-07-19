package com.sms.sms_backend.student.repository;

import com.sms.sms_backend.student.entity.StudentGrade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentGradeRepository extends JpaRepository<StudentGrade, Long> {
}
