package com.sms.sms_backend.student.repository;

import com.sms.sms_backend.student.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
}
