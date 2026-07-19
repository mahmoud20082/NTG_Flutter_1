package com.sms.sms_backend.academic.repository;

import com.sms.sms_backend.academic.entity.SchoolDay;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolDayRepository extends JpaRepository<SchoolDay, Long> {
}
