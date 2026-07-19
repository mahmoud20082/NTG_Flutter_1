package com.sms.sms_backend.academic.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Table(name = "Class_Schedule")
@Data
public class ClassSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "class_schedule_seq")
    @SequenceGenerator(name = "class_schedule_seq", sequenceName = "seq_class_schedule", allocationSize = 1)
    @Column(name = "schedule_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offering_id")
    private SubjectOffering offering;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "day_id")
    private SchoolDay day;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classroom_id")
    private Classroom classroom;

    @Column(name = "period_number")
    private Integer periodNumber;
}
