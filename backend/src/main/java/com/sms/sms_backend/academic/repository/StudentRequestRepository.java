package com.sms.sms_backend.academic.repository;

import com.sms.sms_backend.academic.entity.StudentRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRequestRepository extends JpaRepository<StudentRequest, Long> {
    List<StudentRequest> findByStudentIdOrderByCreatedAtDesc(String studentId);
    List<StudentRequest> findAllByOrderByCreatedAtDesc();
}
