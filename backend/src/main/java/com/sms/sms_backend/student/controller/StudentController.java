package com.sms.sms_backend.student.controller;

import com.sms.sms_backend.student.dto.StudentDto;
import com.sms.sms_backend.student.service.StudentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentDto> findAll() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{username}")
    public StudentDto findById(@PathVariable String username) {
        return studentService.getStudentByUsername(username);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentDto create(@Valid @RequestBody StudentDto dto) {
        try {
            return studentService.createStudent(dto, "123456");
        } catch (ResponseStatusException ex) {
            throw ex;
        } catch (Exception ex) {
            log.error("Failed to create student: {}", ex.getMessage(), ex);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to create student: " + ex.getMessage());
        }
    }

    @PutMapping("/{username}")
    public StudentDto update(@PathVariable String username, @Valid @RequestBody StudentDto dto) {
        return studentService.updateStudentByUsername(username, dto);
    }
    
    @DeleteMapping("/{username}")
    public void delete(@PathVariable String username) {
        studentService.deleteStudentByUsername(username);
    }
}

