package com.example.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransactionDto {
	

    private String transactionId; 
    private LocalDateTime timestamp;
    private String type; // DEBIT, CREDIT, TRANSFER
    private Double amount;
    private Long sourceAccountId;
    private Long targetAccountId;

}
