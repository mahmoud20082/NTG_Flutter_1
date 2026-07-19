package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.academic.dto.SchoolGradeDto;
import com.sms.sms_backend.academic.entity.SchoolGrade;
import com.sms.sms_backend.academic.repository.SchoolGradeRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/school-grades")
public class SchoolGradeController extends CrudController<SchoolGrade, SchoolGradeDto> {
    public SchoolGradeController(SchoolGradeRepository repository) {
        super(repository, SchoolGrade.class, SchoolGradeDto.class);
    }
}
