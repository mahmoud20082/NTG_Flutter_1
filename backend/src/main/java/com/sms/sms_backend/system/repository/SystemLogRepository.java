package com.sms.sms_backend.system.repository;

import com.sms.sms_backend.system.entity.SystemLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SystemLogRepository extends JpaRepository<SystemLog, Long> {
}
