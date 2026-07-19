package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.academic.dto.SubjectDto;
import com.sms.sms_backend.academic.entity.Subject;
import com.sms.sms_backend.academic.repository.SubjectRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController extends CrudController<Subject, SubjectDto> {
    public SubjectController(SubjectRepository repository) {
        super(repository, Subject.class, SubjectDto.class);
    }
}
