package com.sms.sms_backend.academic.repository;

import com.sms.sms_backend.academic.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
