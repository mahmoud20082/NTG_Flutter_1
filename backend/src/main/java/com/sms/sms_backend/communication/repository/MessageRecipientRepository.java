package com.sms.sms_backend.communication.repository;

import com.sms.sms_backend.communication.entity.MessageRecipient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRecipientRepository extends JpaRepository<MessageRecipient, Long> {
}
