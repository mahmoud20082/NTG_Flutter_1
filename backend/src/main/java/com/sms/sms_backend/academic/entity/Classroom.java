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
@Table(name = "Classrooms")
@Data
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "classrooms_seq")
    @SequenceGenerator(name = "classrooms_seq", sequenceName = "seq_classrooms", allocationSize = 1)
    @Column(name = "classroom_id")
    private Long id;

    @Column(name = "room_name")
    private String roomName;

    private Integer capacity;
    private Integer floor;
}
