package com.sms.sms_backend.communication.repository;

import com.sms.sms_backend.communication.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {
}
