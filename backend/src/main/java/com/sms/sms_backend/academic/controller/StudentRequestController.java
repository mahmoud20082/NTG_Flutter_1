package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.academic.dto.StudentRequestDto;
import com.sms.sms_backend.academic.service.StudentRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student-requests")
public class StudentRequestController {

    private final StudentRequestService studentRequestService;

    public StudentRequestController(StudentRequestService studentRequestService) {
        this.studentRequestService = studentRequestService;
    }

    @GetMapping
    public List<StudentRequestDto> getAllRequests() {
        return studentRequestService.getAllRequests();
    }

    @GetMapping("/student/{studentId}")
    public List<StudentRequestDto> getRequestsByStudent(@PathVariable String studentId) {
        return studentRequestService.getRequestsByStudent(studentId);
    }

    @PostMapping
    public StudentRequestDto createRequest(@RequestBody StudentRequestDto requestDto) {
        return studentRequestService.createRequest(requestDto);
    }
    
    @PutMapping("/{id}")
    public StudentRequestDto updateRequest(@PathVariable Long id, @RequestBody StudentRequestDto requestDto) {
        return studentRequestService.updateRequest(id, requestDto);
    }

    @DeleteMapping("/{id}")
    public void deleteRequest(@PathVariable Long id) {
        studentRequestService.deleteRequest(id);
    }
}
