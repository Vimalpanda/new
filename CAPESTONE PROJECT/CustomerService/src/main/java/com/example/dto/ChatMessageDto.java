package com.example.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ChatMessageDto {
	
	
    private Long id;
    
    private Long customerId; // The conversation owner
    private String sender;   // "CUSTOMER" or "ADMIN"
    private String message;
    private LocalDateTime timestamp;

}
