package com.sms.sms_backend.auth.service;

import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import com.sms.sms_backend.student.dto.StudentDto;
import com.sms.sms_backend.auth.entity.RoleName;
import com.sms.sms_backend.auth.entity.User;
import com.sms.sms_backend.student.service.StudentService;
import com.sms.sms_backend.student.repository.StudentRepository;
import com.sms.sms_backend.auth.repository.UserRepository;
import com.sms.sms_backend.auth.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final StudentService studentService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            StudentRepository studentRepository,
            StudentService studentService,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.studentService = studentService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public LoginResult login(String rawUsername, String rawPassword) {
        String username = normalize(rawUsername);
        String password = normalize(rawPassword);

        if (username.isBlank() || password.isBlank()) {
            throw invalidCredentials();
        }

        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(this::invalidCredentials);

        if (!isActive(user) || !passwordMatches(password, user.getPassword())) {
            throw invalidCredentials();
        }

        migrateLegacyPasswordIfNeeded(user, password);

        RoleName roleName = roleName(user);
        if (roleName == RoleName.TEACHER) {
            throw invalidCredentials();
        }
        StudentDto student = roleName == RoleName.STUDENT
                ? studentRepository.findByUser_Id(user.getId()).map(studentService::toDto).orElse(null)
                : null;
        String displayName = roleName == RoleName.ADMIN
                ? user.getUsername()
                : student != null ? student.name() : user.getUsername();

        return new LoginResult(
                user.getUsername(),
                displayName,
                roleName.name(),
                student,
                jwtToken(user.getUsername(), roleName.name()));
    }

    @Transactional
    public void resetPassword(String rawLookup, String rawPassword) {
        String lookup = normalize(rawLookup);
        String password = normalize(rawPassword);

        if (lookup.isBlank() || password.length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid reset request");
        }

        User user = userRepository.findByUsernameIgnoreCase(lookup)
                .or(() -> userRepository.findByEmailIgnoreCase(lookup))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));

        user.setPassword(passwordEncoder.encode(password));
        userRepository.save(user);
    }

    @Transactional
    public LoginResult updateProfile(String rawUsername, String name, String email, String phone, String photo) {
        String username = normalize(rawUsername);
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (name != null) {
            String[] parts = name.trim().split("\\s+", 2);
            user.setFirstName(parts[0]);
            if (parts.length > 1) {
                user.setLastName(parts[1]);
            } else {
                user.setLastName("");
            }
        }
        if (email != null) user.setEmail(email);
        if (phone != null) user.setPhone(phone);
        if (photo != null) user.setProfilePhoto(photo);

        user = userRepository.save(user);
        
        RoleName roleName = roleName(user);
        if (roleName == RoleName.TEACHER) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Teacher authentication is disabled");
        }
        StudentDto student = roleName == RoleName.STUDENT
                ? studentRepository.findByUser_Id(user.getId()).map(studentService::toDto).orElse(null)
                : null;
        
        String token = jwtService.generateToken(user.getUsername(), roleName.name());
        
        String displayName = roleName == RoleName.ADMIN
                ? user.getFirstName() + (user.getLastName() != null && !user.getLastName().isBlank() ? " " + user.getLastName() : "")
                : student != null ? student.name() : user.getUsername();

        return new LoginResult(
                user.getUsername(),
                displayName,
                roleName.name(),
                student,
                token
        );
    }

    public LoginResult changePassword(String rawUsername, String rawCurrentPassword, String rawNewPassword) {
        String username = normalize(rawUsername);
        String currentPassword = normalize(rawCurrentPassword);
        String newPassword = normalize(rawNewPassword);

        if (newPassword.length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password must be at least 6 characters");
        }

        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(this::invalidCredentials);

        if (!isActive(user) || !passwordMatches(currentPassword, user.getPassword())) {
            throw invalidCredentials();
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        RoleName roleName = roleName(user);
        if (roleName == RoleName.TEACHER) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Teacher authentication is disabled");
        }
        StudentDto student = roleName == RoleName.STUDENT
                ? studentRepository.findByUser_Id(user.getId()).map(studentService::toDto).orElse(null)
                : null;
        String displayName = roleName == RoleName.ADMIN
                ? user.getUsername()
                : student != null ? student.name() : user.getUsername();

        return new LoginResult(
                user.getUsername(),
                displayName,
                roleName.name(),
                student,
                jwtToken(user.getUsername(), roleName.name()));
    }

    public boolean passwordMatches(String rawPassword, String storedPassword) {
        String password = normalize(rawPassword);
        String stored = normalize(storedPassword);

        if (stored.isBlank()) {
            return false;
        }
        if (isBcrypt(stored)) {
            return passwordEncoder.matches(password, stored);
        }
        return MessageDigest.isEqual(
                stored.getBytes(StandardCharsets.UTF_8),
                password.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String encodePassword(String rawPassword) {
        String password = normalize(rawPassword);
        if (password.length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password must be at least 6 characters");
        }
        return passwordEncoder.encode(password);
    }

    private void migrateLegacyPasswordIfNeeded(User user, String rawPassword) {
        if (!isBcrypt(user.getPassword())) {
            user.setPassword(passwordEncoder.encode(rawPassword));
            userRepository.save(user);
        }
    }

    private RoleName roleName(User user) {
        return user.getRole() == null || user.getRole().getName() == null
                ? RoleName.STUDENT
                : user.getRole().getName();
    }

    private boolean isActive(User user) {
        return !"INACTIVE".equalsIgnoreCase(String.valueOf(user.getStatus()));
    }

    private boolean isBcrypt(String value) {
        return value != null && (value.startsWith("$2a$") || value.startsWith("$2b$") || value.startsWith("$2y$"));
    }

    private String jwtToken(String username, String role) {
        return jwtService.generateToken(username, role);
    }

    private String normalize(String value) {
        return String.valueOf(value == null ? "" : value).trim();
    }

    private ResponseStatusException invalidCredentials() {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
    }

    public record LoginResult(
            String username,
            String displayName,
            String role,
            StudentDto student,
            String token) {
    }
}
