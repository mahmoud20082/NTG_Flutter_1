package com.sms.sms_backend.academic.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "School_Days")
@Data
public class SchoolDay {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "school_days_seq")
    @SequenceGenerator(name = "school_days_seq", sequenceName = "seq_school_days", allocationSize = 1)
    @Column(name = "day_id")
    private Long id;

    @Column(name = "day_name")
    private String dayName;

    @Column(name = "is_school_day")
    private Boolean schoolDay;
}
