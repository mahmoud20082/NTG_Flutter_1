package com.sms.sms_backend.student.controller;

import com.sms.sms_backend.student.service.TodoItemService;
import com.sms.sms_backend.student.service.TodoItemService.TodoApiRecord;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoItemController {

    private final TodoItemService todoItemService;

    public TodoItemController(TodoItemService todoItemService) {
        this.todoItemService = todoItemService;
    }

    @GetMapping
    public List<TodoApiRecord> findAll() {
        return todoItemService.findAll();
    }

    @GetMapping("/{id}")
    public TodoApiRecord findById(@PathVariable Long id) {
        return todoItemService.findById(id);
    }

    @PostMapping
    public TodoApiRecord create(@RequestBody TodoApiRecord request) {
        return todoItemService.create(request);
    }

    @PutMapping("/{id}")
    public TodoApiRecord update(@PathVariable Long id, @RequestBody TodoApiRecord request) {
        return todoItemService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        todoItemService.delete(id);
    }
}
