package com.sms.sms_backend.student.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.student.dto.ParentDto;
import com.sms.sms_backend.student.entity.Parent;
import com.sms.sms_backend.student.repository.ParentRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parents")
public class ParentController extends CrudController<Parent, ParentDto> {
    public ParentController(ParentRepository repository) {
        super(repository, Parent.class, ParentDto.class);
    }
}
