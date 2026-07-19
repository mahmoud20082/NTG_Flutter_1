package com.sms.sms_backend.student.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.student.dto.BadgeTaskDto;
import com.sms.sms_backend.student.entity.BadgeTask;
import com.sms.sms_backend.student.repository.BadgeTaskRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/badge-tasks")
public class BadgeTaskController extends CrudController<BadgeTask, BadgeTaskDto> {
    public BadgeTaskController(BadgeTaskRepository repository) {
        super(repository, BadgeTask.class, BadgeTaskDto.class);
    }
}
