package com.sms.sms_backend.communication.entity;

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
import com.sms.sms_backend.auth.entity.User;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "Message_Recipients")
@Data
public class MessageRecipient {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "message_recipients_seq")
    @SequenceGenerator(name = "message_recipients_seq", sequenceName = "seq_message_recipients", allocationSize = 1)
    @Column(name = "recipient_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "message_id")
    private Message message;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "is_read")
    private Boolean read;

    @Column(name = "read_at")
    private LocalDateTime readAt;
}
