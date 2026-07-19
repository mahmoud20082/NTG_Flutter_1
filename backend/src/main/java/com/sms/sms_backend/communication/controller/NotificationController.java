package com.sms.sms_backend.communication.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.communication.dto.NotificationDto;
import com.sms.sms_backend.communication.entity.Notification;
import com.sms.sms_backend.communication.repository.NotificationRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController extends CrudController<Notification, NotificationDto> {
    public NotificationController(NotificationRepository repository) {
        super(repository, Notification.class, NotificationDto.class);
    }
}
