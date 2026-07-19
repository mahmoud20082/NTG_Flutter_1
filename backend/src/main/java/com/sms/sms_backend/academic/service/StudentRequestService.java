package com.sms.sms_backend.academic.service;

import com.sms.sms_backend.academic.dto.StudentRequestDto;
import com.sms.sms_backend.academic.entity.StudentRequest;
import com.sms.sms_backend.academic.repository.StudentRequestRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentRequestService {

    private final StudentRequestRepository repository;

    public StudentRequestService(StudentRequestRepository repository) {
        this.repository = repository;
    }

    public List<StudentRequestDto> getAllRequests() {
        return repository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<StudentRequestDto> getRequestsByStudent(String studentId) {
        return repository.findByStudentIdOrderByCreatedAtDesc(studentId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public StudentRequestDto createRequest(StudentRequestDto dto) {
        StudentRequest entity = new StudentRequest();
        entity.setStudentId(dto.getStudentId());
        entity.setType(dto.getType());
        entity.setSubject(dto.getSubject());
        entity.setMessage(dto.getMessage());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : "pending");
        entity.setReply(dto.getReply());
        
        if (dto.getCreatedAt() != null) {
            entity.setCreatedAt(dto.getCreatedAt());
        } else {
            entity.setCreatedAt(LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME));
        }

        StudentRequest saved = repository.save(entity);
        return mapToDto(saved);
    }
    
    public StudentRequestDto updateRequest(Long id, StudentRequestDto dto) {
        StudentRequest entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Request not found"));
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        if (dto.getReply() != null) entity.setReply(dto.getReply());
        
        StudentRequest saved = repository.save(entity);
        return mapToDto(saved);
    }
    
    public void deleteRequest(Long id) {
        repository.deleteById(id);
    }

    private StudentRequestDto mapToDto(StudentRequest entity) {
        return new StudentRequestDto(
                entity.getId(),
                entity.getStudentId(),
                entity.getType(),
                entity.getSubject(),
                entity.getMessage(),
                entity.getStatus(),
                entity.getReply(),
                entity.getCreatedAt()
        );
    }
}
