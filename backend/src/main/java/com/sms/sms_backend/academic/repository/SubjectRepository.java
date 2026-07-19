package com.sms.sms_backend.academic.repository;

import com.sms.sms_backend.academic.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
