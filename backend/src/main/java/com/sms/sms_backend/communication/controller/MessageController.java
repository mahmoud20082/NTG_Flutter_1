package com.sms.sms_backend.communication.controller;

import com.sms.sms_backend.communication.service.InboxMessageService;
import com.sms.sms_backend.communication.service.InboxMessageService.MessageApiRecord;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final InboxMessageService inboxMessageService;
    private final org.springframework.messaging.simp.SimpMessagingTemplate messagingTemplate;

    public MessageController(InboxMessageService inboxMessageService, org.springframework.messaging.simp.SimpMessagingTemplate messagingTemplate) {
        this.inboxMessageService = inboxMessageService;
        this.messagingTemplate = messagingTemplate;
    }

    @GetMapping
    public List<MessageApiRecord> findAll() {
        return inboxMessageService.findAll();
    }

    @GetMapping("/{id}")
    public MessageApiRecord findById(@PathVariable Long id) {
        return inboxMessageService.findById(id);
    }

    @PostMapping
    public MessageApiRecord create(@RequestBody MessageApiRecord request) {
        MessageApiRecord created = inboxMessageService.create(request);
        messagingTemplate.convertAndSend("/topic/messages", created);
        return created;
    }

    @PutMapping("/{id}")
    public MessageApiRecord update(@PathVariable Long id, @RequestBody MessageApiRecord request) {
        return inboxMessageService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        inboxMessageService.delete(id);
    }
}
