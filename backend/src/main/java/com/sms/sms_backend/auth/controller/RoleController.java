package com.sms.sms_backend.auth.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.auth.dto.RoleDto;
import com.sms.sms_backend.auth.entity.Role;
import com.sms.sms_backend.auth.repository.RoleRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/roles")
public class RoleController extends CrudController<Role, RoleDto> {
    public RoleController(RoleRepository repository) {
        super(repository, Role.class, RoleDto.class);
    }
}
