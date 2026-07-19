package com.sms.sms_backend.academic.repository;

import com.sms.sms_backend.academic.entity.ClassSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassScheduleRepository extends JpaRepository<ClassSchedule, Long> {
}
