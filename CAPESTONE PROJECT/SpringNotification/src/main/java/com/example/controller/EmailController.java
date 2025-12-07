package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.EmailDto;
import com.example.service.NotificationService;

@RestController
@RequestMapping("/email")
public class EmailController {
	
	@Autowired
	private NotificationService emailService;
	
	@PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailDto  request) {
        if(request.getTo() == null || request.getTo().isEmpty()) {
            return ResponseEntity.badRequest().body("Error: 'To' field cannot be empty");
        }

        emailService.sendSimpleEmail(request.getTo(), request.getSubject(), request.getBody());
        
        return ResponseEntity.ok("Email queued successfully.");
    }

}
