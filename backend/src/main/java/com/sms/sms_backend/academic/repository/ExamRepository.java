package com.sms.sms_backend.academic.repository;

import com.sms.sms_backend.academic.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamRepository extends JpaRepository<Exam, Long> {
}
