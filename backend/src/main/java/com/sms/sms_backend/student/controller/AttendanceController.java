package com.sms.sms_backend.student.controller;

import com.sms.sms_backend.student.service.AttendanceService;
import com.sms.sms_backend.student.service.AttendanceService.AttendanceApiRecord;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping
    public List<AttendanceApiRecord> findAll() {
        return attendanceService.findAll();
    }

    @GetMapping("/{id}")
    public AttendanceApiRecord findById(@PathVariable Long id) {
        return attendanceService.findById(id);
    }

    @PostMapping
    public AttendanceApiRecord create(@RequestBody AttendanceApiRecord request) {
        return attendanceService.create(request);
    }

    @PutMapping("/{id}")
    public AttendanceApiRecord update(@PathVariable Long id, @RequestBody AttendanceApiRecord request) {
        return attendanceService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        attendanceService.delete(id);
    }
}
