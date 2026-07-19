package com.sms.sms_backend.student.service;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.sms.sms_backend.auth.repository.UserRepository;
import com.sms.sms_backend.student.entity.Attendance;
import com.sms.sms_backend.student.entity.Student;
import com.sms.sms_backend.student.repository.AttendanceRepository;
import com.sms.sms_backend.student.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;

    public AttendanceService(
            AttendanceRepository attendanceRepository,
            StudentRepository studentRepository,
            UserRepository userRepository) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
    }

    public List<AttendanceApiRecord> findAll() {
        return attendanceRepository.findAll().stream().map(this::toApiRecord).toList();
    }

    public AttendanceApiRecord findById(Long id) {
        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Attendance record not found"));
        return toApiRecord(attendance);
    }

    public AttendanceApiRecord create(AttendanceApiRecord request) {
        Attendance attendance = new Attendance();
        attendance.setStudent(resolveStudent(request.studentId()));
        attendance.setAttendanceDate(parseDate(request.date()));
        attendance.setStatus(normalizeStatus(request.status()));
        return toApiRecord(attendanceRepository.save(attendance));
    }

    public AttendanceApiRecord update(Long id, AttendanceApiRecord request) {
        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Attendance record not found"));
        if (request.studentId() != null && !request.studentId().isBlank()) {
            attendance.setStudent(resolveStudent(request.studentId()));
        }
        if (request.date() != null && !request.date().isBlank()) {
            attendance.setAttendanceDate(parseDate(request.date()));
        }
        if (request.status() != null && !request.status().isBlank()) {
            attendance.setStatus(normalizeStatus(request.status()));
        }
        return toApiRecord(attendanceRepository.save(attendance));
    }

    public void delete(Long id) {
        if (!attendanceRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Attendance record not found");
        }
        attendanceRepository.deleteById(id);
    }

    private AttendanceApiRecord toApiRecord(Attendance attendance) {
        String studentId = "";
        if (attendance.getStudent() != null && attendance.getStudent().getUser() != null) {
            studentId = attendance.getStudent().getUser().getUsername();
        } else if (attendance.getStudent() != null) {
            studentId = String.valueOf(attendance.getStudent().getStudentId());
        }
        return new AttendanceApiRecord(
                attendance.getId(),
                studentId,
                attendance.getAttendanceDate() == null ? "" : attendance.getAttendanceDate().toString(),
                attendance.getStatus() == null ? "present" : attendance.getStatus(),
                attendance.getAttendanceDate() == null ? "" : attendance.getAttendanceDate().toString());
    }

    private Student resolveStudent(String studentId) {
        if (studentId == null || studentId.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Student id is required");
        }
        return userRepository.findByUsernameIgnoreCase(studentId.trim())
                .flatMap(user -> studentRepository.findByUser_Id(user.getId()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    private LocalDate parseDate(String value) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date is required");
        }
        return LocalDate.parse(value.trim().substring(0, Math.min(10, value.trim().length())));
    }

    private String normalizeStatus(String status) {
        String value = String.valueOf(status == null ? "present" : status).trim().toLowerCase();
        return value.isBlank() ? "present" : value;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record AttendanceApiRecord(
            Long id,
            String studentId,
            String date,
            String status,
            String createdAt) {
    }
}
