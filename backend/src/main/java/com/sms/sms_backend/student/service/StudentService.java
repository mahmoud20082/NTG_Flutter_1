package com.sms.sms_backend.student.service;

import com.sms.sms_backend.system.config.DatabaseDefaults;

import com.sms.sms_backend.student.dto.StudentDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sms.sms_backend.auth.entity.Role;
import com.sms.sms_backend.auth.entity.RoleName;
import com.sms.sms_backend.student.entity.Student;
import com.sms.sms_backend.auth.entity.User;
import com.sms.sms_backend.auth.repository.RoleRepository;
import com.sms.sms_backend.student.repository.StudentRepository;
import com.sms.sms_backend.auth.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final DatabaseDefaults defaults;
    private final PasswordEncoder passwordEncoder;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public StudentService(
            StudentRepository studentRepository,
            UserRepository userRepository,
            RoleRepository roleRepository,
            DatabaseDefaults defaults,
            PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.defaults = defaults;
        this.passwordEncoder = passwordEncoder;
    }

    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(student -> toDto(student, student.getUser()))
                .toList();
    }

    public StudentDto getStudentByUsername(String username) {
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student account not found"));
        return studentRepository.findByUser_Id(user.getId())
                .map(student -> toDto(student, user))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student profile not found"));
    }

    public StudentDto createStudent(StudentDto dto, String password) {
        Role role = roleRepository.findByName(RoleName.STUDENT)
                .orElseGet(() -> roleRepository.save(new Role(null, RoleName.STUDENT, "Student")));
        String username = String.valueOf(dto.id() == null ? "" : dto.id()).trim();
        if (username.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Student id is required");
        }
        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Student id already exists");
        }
        String encodedPassword = encodePassword(password);

        User user = new User();
        user.setUsername(username);
        user.setEmail(emailOrGenerated(dto.email(), username));
        user.setPassword(encodedPassword);
        setName(user, dto.name());
        user.setPhone(dto.phone());
        user.setStatus("ACTIVE");
        user.setRole(role);
        User savedUser = userRepository.save(user);

        Student student = new Student();
        student.setUser(savedUser);
        Long gradeId = defaults.defaultGradeId();
        if (gradeId != null) {
            com.sms.sms_backend.academic.entity.SchoolGrade grade = new com.sms.sms_backend.academic.entity.SchoolGrade();
            grade.setId(gradeId);
            student.setGrade(grade);
        }
        
        Long termId = defaults.defaultTermId();
        if (termId != null) {
            com.sms.sms_backend.academic.entity.AcademicTerm term = new com.sms.sms_backend.academic.entity.AcademicTerm();
            term.setId(termId);
            student.setCurrentTerm(term);
        }
        student.setEnrollmentDate(LocalDate.now());
        student.setParentPhone(dto.parentPhone());
        student.setGovernorate(dto.governorate());
        student.setGovernorateCode(dto.governorateCode());
        student.setAcademicYear(dto.year());
        student.setClassName(dto.className());
        student.setFatherNationalId(dto.fatherNationalId());
        student.setMotherNationalId(dto.motherNationalId());
        student.setPhoto(dto.photo());
        student.setDocumentsJson(toJson(dto.documents()));
        return toDto(studentRepository.save(student));
    }

    public StudentDto updateStudentByUsername(String username, StudentDto dto) {
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student account not found"));
        Student student = studentRepository.findByUser_Id(user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student profile not found"));

        String requestedUsername = String.valueOf(dto.id() == null ? "" : dto.id()).trim();
        if (!requestedUsername.isBlank() && !user.getUsername().equalsIgnoreCase(requestedUsername)) {
            if (userRepository.existsByUsernameIgnoreCase(requestedUsername)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Student id already exists");
            }
            user.setUsername(requestedUsername);
        }

        user.setEmail(emailOrGenerated(dto.email(), user.getUsername()));
        user.setPhone(dto.phone());
        setName(user, dto.name());
        userRepository.save(user);

        student.setParentPhone(dto.parentPhone());
        student.setGovernorate(dto.governorate());
        student.setGovernorateCode(dto.governorateCode());
        student.setAcademicYear(dto.year());
        student.setClassName(dto.className());
        student.setFatherNationalId(dto.fatherNationalId());
        student.setMotherNationalId(dto.motherNationalId());
        student.setPhoto(dto.photo());
        student.setDocumentsJson(toJson(dto.documents()));
        return toDto(studentRepository.save(student));
    }

    public void deleteStudentByUsername(String username) {
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student account not found"));
        studentRepository.findByUser_Id(user.getId()).ifPresent(studentRepository::delete);
        userRepository.delete(user);
    }

    public StudentDto toDto(Student student) {
        return toDto(student, student.getUser());
    }

    public StudentDto toDto(Student student, User user) {
        if (user == null) {
            return new StudentDto(
                    String.valueOf(student.getStudentId()),
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    student.getParentPhone(),
                    student.getPhoto(),
                    student.getFatherNationalId(),
                    student.getMotherNationalId(),
                    parseDocuments(student.getDocumentsJson()),
                    createdAt(student));
        }

        return new StudentDto(
                user.getUsername(),
                fullName(user),
                value(student.getGovernorate()),
                value(student.getGovernorateCode()),
                value(student.getAcademicYear()),
                value(student.getClassName()),
                user.getPhone(),
                user.getEmail(),
                student.getParentPhone(),
                student.getPhoto(),
                student.getFatherNationalId(),
                student.getMotherNationalId(),
                parseDocuments(student.getDocumentsJson()),
                createdAt(student));
    }

    private void setName(User user, String fullName) {
        String normalized = String.valueOf(fullName == null ? "" : fullName).trim();
        if (normalized.isBlank()) {
            user.setFirstName("Student");
            user.setLastName("User");
            return;
        }

        String[] parts = normalized.split("\\s+", 2);
        user.setFirstName(parts[0]);
        user.setLastName(parts.length > 1 ? parts[1] : "-");
    }

    private String fullName(User user) {
        return (String.valueOf(user.getFirstName() == null ? "" : user.getFirstName()) + " "
                + String.valueOf(user.getLastName() == null ? "" : user.getLastName())).trim();
    }

    private String emailOrGenerated(String email, String username) {
        String value = String.valueOf(email == null ? "" : email).trim();
        if (!value.isBlank()) {
            return value;
        }
        return username.toLowerCase(Locale.ROOT) + "@school.local";
    }

    private String encodePassword(String rawPassword) {
        String password = String.valueOf(rawPassword == null ? "" : rawPassword).trim();
        if (password.length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password must be at least 6 characters");
        }
        return passwordEncoder.encode(password);
    }

    private String value(String value) {
        return value == null ? "" : value;
    }

    private String createdAt(Student student) {
        return student.getEnrollmentDate() == null ? "" : student.getEnrollmentDate().toString();
    }

    private String toJson(Map<String, String> documents) {
        if (documents == null || documents.isEmpty()) {
            return "{}";
        }
        try {
            return objectMapper.writeValueAsString(documents);
        } catch (JsonProcessingException ex) {
            return "{}";
        }
    }

    private Map<String, String> parseDocuments(String json) {
        if (json == null || json.isBlank()) {
            return Map.of();
        }
        try {
            return objectMapper.readValue(json, new TypeReference<>() {
            });
        } catch (JsonProcessingException ex) {
            return Map.of();
        }
    }
}
