package com.sms.sms_backend.student.repository;

import com.sms.sms_backend.student.entity.StudentExamResult;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentExamResultRepository extends JpaRepository<StudentExamResult, Long> {
}
