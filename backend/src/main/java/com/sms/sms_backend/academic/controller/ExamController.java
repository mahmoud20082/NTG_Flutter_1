package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.academic.dto.ExamDto;
import com.sms.sms_backend.academic.entity.Exam;
import com.sms.sms_backend.academic.repository.ExamRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exams")
public class ExamController extends CrudController<Exam, ExamDto> {
    public ExamController(ExamRepository repository) {
        super(repository, Exam.class, ExamDto.class);
    }
}
