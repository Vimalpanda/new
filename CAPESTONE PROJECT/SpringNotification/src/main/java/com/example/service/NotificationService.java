package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Value;

@Service
public class NotificationService {
	
	@Autowired
    private JavaMailSender mailSender;
	
	@Value("${spring.mail.username}")
    private String fromEmail;
	

    public void sendSimpleEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail); 
            message.setTo(to);
            message.setText(body);
            message.setSubject(subject);

            mailSender.send(message);
            System.out.println("Mail sent to " + to);
        } catch (Exception e) {
            
            throw new RuntimeException("Failed to send email: " + e.getMessage());
        }
    }

}
