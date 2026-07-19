package com.sms.sms_backend.system.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.system.dto.AdminDto;
import com.sms.sms_backend.system.entity.Admin;
import com.sms.sms_backend.system.repository.AdminRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admins")
public class AdminController extends CrudController<Admin, AdminDto> {
    public AdminController(AdminRepository repository) {
        super(repository, Admin.class, AdminDto.class);
    }
}
