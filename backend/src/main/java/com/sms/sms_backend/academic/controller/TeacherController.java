package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.academic.dto.TeacherDto;
import com.sms.sms_backend.academic.entity.Teacher;
import com.sms.sms_backend.academic.repository.TeacherRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController extends CrudController<Teacher, TeacherDto> {
    public TeacherController(TeacherRepository repository) {
        super(repository, Teacher.class, TeacherDto.class);
    }
}
