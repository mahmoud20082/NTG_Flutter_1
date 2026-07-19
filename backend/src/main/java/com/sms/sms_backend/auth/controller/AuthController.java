package com.sms.sms_backend.auth.controller;

import com.sms.sms_backend.student.dto.StudentDto;


import com.sms.sms_backend.auth.entity.RoleName;
import com.sms.sms_backend.auth.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        AuthService.LoginResult result = authService.login(request.username(), request.password());
        return new LoginResponse(
                result.username(),
                result.displayName(),
                RoleName.valueOf(result.role()),
                result.student(),
                result.token());
    }

    @PostMapping("/reset-password")
    public void resetPassword(@RequestBody ResetPasswordRequest request) {
        authService.resetPassword(request.lookup(), request.password());
    }

    @PostMapping("/change-password")
    public LoginResponse changePassword(@RequestBody ChangePasswordRequest request, Principal principal) {
        AuthService.LoginResult result = authService.changePassword(
                principal.getName(),
                request.currentPassword(),
                request.newPassword());
        return new LoginResponse(
                result.username(),
                result.displayName(),
                RoleName.valueOf(result.role()),
                result.student(),
                result.token());
    }

    @PutMapping("/profile")
    public LoginResponse updateProfile(@RequestBody UpdateProfileRequest request, Principal principal) {
        AuthService.LoginResult result = authService.updateProfile(
                principal.getName(),
                request.name(),
                request.email(),
                request.phone(),
                request.photo());
        return new LoginResponse(
                result.username(),
                result.displayName(),
                RoleName.valueOf(result.role()),
                result.student(),
                result.token());
    }

    public record LoginRequest(String username, String password) {
    }

    public record ResetPasswordRequest(String lookup, String password) {
    }

    public record ChangePasswordRequest(String currentPassword, String newPassword) {
    }

    public record UpdateProfileRequest(String name, String email, String phone, String photo) {
    }

    public record LoginResponse(
            String username,
            String displayName,
            RoleName role,
            StudentDto student,
            String token) {
    }
}
