package com.sms.sms_backend.academic.repository;

import com.sms.sms_backend.academic.entity.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
}
