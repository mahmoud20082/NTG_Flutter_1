package com.sms.sms_backend.academic.controller;

import com.sms.sms_backend.core.controller.CrudController;

import com.sms.sms_backend.academic.dto.ClassScheduleDto;
import com.sms.sms_backend.academic.dto.SimpleScheduleDto;
import com.sms.sms_backend.academic.entity.ClassSchedule;
import com.sms.sms_backend.academic.repository.ClassScheduleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/class-schedule")
public class ClassScheduleController extends CrudController<ClassSchedule, ClassScheduleDto> {
    public ClassScheduleController(ClassScheduleRepository repository) {
        super(repository, ClassSchedule.class, ClassScheduleDto.class);
        // Initialize with sample data
        initializeSampleData();
    }

    // In-memory storage for simple schedule records (temporary solution)
    private final Map<Long, SimpleScheduleDto> simpleScheduleStore = new ConcurrentHashMap<>();
    private Long nextId = 1L;

    private void initializeSampleData() {
        SimpleScheduleDto lesson1 = new SimpleScheduleDto();
        lesson1.setId(nextId++);
        lesson1.setClassName("1A");
        lesson1.setDay("Sunday");
        lesson1.setTime("08:00 - 09:00");
        lesson1.setSubject("Mathematics");
        lesson1.setTeacher("Dr. Ahmed");

        SimpleScheduleDto lesson2 = new SimpleScheduleDto();
        lesson2.setId(nextId++);
        lesson2.setClassName("1A");
        lesson2.setDay("Sunday");
        lesson2.setTime("09:00 - 10:00");
        lesson2.setSubject("Arabic");
        lesson2.setTeacher("Mrs. Fatima");

        SimpleScheduleDto lesson3 = new SimpleScheduleDto();
        lesson3.setId(nextId++);
        lesson3.setClassName("1B");
        lesson3.setDay("Monday");
        lesson3.setTime("08:00 - 09:00");
        lesson3.setSubject("English");
        lesson3.setTeacher("Mr. Mohamed");

        simpleScheduleStore.put(lesson1.getId(), lesson1);
        simpleScheduleStore.put(lesson2.getId(), lesson2);
        simpleScheduleStore.put(lesson3.getId(), lesson3);
    }

    // Custom endpoint for frontend's simpler structure
    @GetMapping("/simple")
    public List<SimpleScheduleDto> getAllSimple() {
        return new ArrayList<>(simpleScheduleStore.values());
    }

    @PostMapping("/simple")
    public SimpleScheduleDto createSimple(@RequestBody SimpleScheduleDto dto) {
        dto.setId(nextId++);
        simpleScheduleStore.put(dto.getId(), dto);
        return dto;
    }

    @PutMapping("/simple/{id}")
    public SimpleScheduleDto updateSimple(@PathVariable Long id, @RequestBody SimpleScheduleDto dto) {
        dto.setId(id);
        simpleScheduleStore.put(id, dto);
        return dto;
    }

    @DeleteMapping("/simple/{id}")
    public void deleteSimple(@PathVariable Long id) {
        simpleScheduleStore.remove(id);
    }
}
