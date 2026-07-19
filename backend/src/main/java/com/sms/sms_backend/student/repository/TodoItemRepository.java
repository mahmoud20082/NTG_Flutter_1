package com.sms.sms_backend.student.repository;

import com.sms.sms_backend.student.entity.TodoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoItemRepository extends JpaRepository<TodoItem, Long> {
}
