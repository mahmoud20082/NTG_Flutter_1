package com.sms.sms_backend.student.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import com.sms.sms_backend.system.entity.Admin;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "Badge_Tasks")
@Data
public class BadgeTask {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "badge_tasks_seq")
    @SequenceGenerator(name = "badge_tasks_seq", sequenceName = "seq_badge_tasks", allocationSize = 1)
    @Column(name = "task_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id")
    private Admin admin;

    private String title;

    @Lob
    private String description;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}
