package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.ChatMessage;
import com.example.service.ChatMessageService;


@RestController
@RequestMapping("/chat")
public class ChatMessageController {

    @Autowired
    private ChatMessageService service;

    // Customer sends message
    @PostMapping("/{customerId}/send")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ChatMessage sendMessage(@PathVariable Long customerId, @RequestParam String message) {
        return service.saveMessage(customerId, "CUSTOMER", message);
    }

    // Admin sends message 
    @PostMapping("/{customerId}/admin-reply")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ChatMessage adminReply(@PathVariable Long customerId, @RequestParam String message) {
        return service.saveMessage(customerId, "ADMIN", message);
    }

    // Get History
    @GetMapping("/{customerId}")
    @PreAuthorize("hasRole('ROLE_CUSTOMER') OR hasRole('ROLE_ADMIN')")
    public List<ChatMessage> getHistory(@PathVariable Long customerId) {
        return service.getMessages(customerId);
    }
}