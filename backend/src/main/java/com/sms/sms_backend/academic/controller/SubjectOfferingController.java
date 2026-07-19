package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.academic.dto.SubjectOfferingDto;
import com.sms.sms_backend.academic.entity.SubjectOffering;
import com.sms.sms_backend.academic.repository.SubjectOfferingRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/subject-offerings")
public class SubjectOfferingController extends CrudController<SubjectOffering, SubjectOfferingDto> {
    public SubjectOfferingController(SubjectOfferingRepository repository) {
        super(repository, SubjectOffering.class, SubjectOfferingDto.class);
    }
}
