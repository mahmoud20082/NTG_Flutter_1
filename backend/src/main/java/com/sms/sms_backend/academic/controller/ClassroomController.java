package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.academic.dto.ClassroomDto;
import com.sms.sms_backend.academic.entity.Classroom;
import com.sms.sms_backend.academic.repository.ClassroomRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/classrooms")
public class ClassroomController extends CrudController<Classroom, ClassroomDto> {
    public ClassroomController(ClassroomRepository repository) {
        super(repository, Classroom.class, ClassroomDto.class);
    }
}
