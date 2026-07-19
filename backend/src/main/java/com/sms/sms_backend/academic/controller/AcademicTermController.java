package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.academic.dto.AcademicTermDto;
import com.sms.sms_backend.academic.entity.AcademicTerm;
import com.sms.sms_backend.academic.repository.AcademicTermRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/academic-terms")
public class AcademicTermController extends CrudController<AcademicTerm, AcademicTermDto> {
    public AcademicTermController(AcademicTermRepository repository) {
        super(repository, AcademicTerm.class, AcademicTermDto.class);
    }
}
