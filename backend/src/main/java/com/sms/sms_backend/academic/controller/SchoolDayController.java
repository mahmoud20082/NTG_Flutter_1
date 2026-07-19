package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.academic.dto.SchoolDayDto;
import com.sms.sms_backend.academic.entity.SchoolDay;
import com.sms.sms_backend.academic.repository.SchoolDayRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/school-days")
public class SchoolDayController extends CrudController<SchoolDay, SchoolDayDto> {
    public SchoolDayController(SchoolDayRepository repository) {
        super(repository, SchoolDay.class, SchoolDayDto.class);
    }
}
