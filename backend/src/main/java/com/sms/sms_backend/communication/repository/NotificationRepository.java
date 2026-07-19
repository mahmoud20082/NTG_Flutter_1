package com.sms.sms_backend.communication.repository;

import com.sms.sms_backend.communication.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
