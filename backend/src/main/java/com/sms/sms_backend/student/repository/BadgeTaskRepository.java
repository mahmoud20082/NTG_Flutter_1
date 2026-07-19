package com.sms.sms_backend.student.repository;

import com.sms.sms_backend.student.entity.BadgeTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BadgeTaskRepository extends JpaRepository<BadgeTask, Long> {
}
