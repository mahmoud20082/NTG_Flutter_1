package com.sms.sms_backend.communication.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.communication.dto.MessageRecipientDto;
import com.sms.sms_backend.communication.entity.MessageRecipient;
import com.sms.sms_backend.communication.repository.MessageRecipientRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/message-recipients")
public class MessageRecipientController extends CrudController<MessageRecipient, MessageRecipientDto> {
    public MessageRecipientController(MessageRecipientRepository repository) {
        super(repository, MessageRecipient.class, MessageRecipientDto.class);
    }
}
