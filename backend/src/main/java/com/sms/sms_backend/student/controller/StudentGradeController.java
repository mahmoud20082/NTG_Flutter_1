package com.sms.sms_backend.student.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.student.dto.StudentGradeDto;
import com.sms.sms_backend.student.entity.StudentGrade;
import com.sms.sms_backend.student.repository.StudentGradeRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student-grades")
public class StudentGradeController extends CrudController<StudentGrade, StudentGradeDto> {
    public StudentGradeController(StudentGradeRepository repository) {
        super(repository, StudentGrade.class, StudentGradeDto.class);
    }
}
