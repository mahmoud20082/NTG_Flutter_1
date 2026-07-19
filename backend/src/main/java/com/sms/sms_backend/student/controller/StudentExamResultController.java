package com.sms.sms_backend.student.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.student.dto.StudentExamResultDto;
import com.sms.sms_backend.student.entity.StudentExamResult;
import com.sms.sms_backend.student.repository.StudentExamResultRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student-exam-results")
public class StudentExamResultController extends CrudController<StudentExamResult, StudentExamResultDto> {
    public StudentExamResultController(StudentExamResultRepository repository) {
        super(repository, StudentExamResult.class, StudentExamResultDto.class);
    }
}
