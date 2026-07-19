package com.sms.sms_backend.system.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.system.dto.SystemLogDto;
import com.sms.sms_backend.system.entity.SystemLog;
import com.sms.sms_backend.system.repository.SystemLogRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/system-logs")
public class SystemLogController extends CrudController<SystemLog, SystemLogDto> {
    public SystemLogController(SystemLogRepository repository) {
        super(repository, SystemLog.class, SystemLogDto.class);
    }
}
