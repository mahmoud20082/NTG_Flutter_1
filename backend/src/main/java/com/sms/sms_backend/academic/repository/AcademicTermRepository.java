package com.sms.sms_backend.academic.repository;

import com.sms.sms_backend.academic.entity.AcademicTerm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AcademicTermRepository extends JpaRepository<AcademicTerm, Long> {
}
