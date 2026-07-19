package com.sms.sms_backend.student.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.student.dto.StudentParentDto;
import com.sms.sms_backend.student.entity.StudentParent;
import com.sms.sms_backend.student.repository.StudentParentRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student-parents")
public class StudentParentController extends CrudController<StudentParent, StudentParentDto> {
    public StudentParentController(StudentParentRepository repository) {
        super(repository, StudentParent.class, StudentParentDto.class);
    }
}
