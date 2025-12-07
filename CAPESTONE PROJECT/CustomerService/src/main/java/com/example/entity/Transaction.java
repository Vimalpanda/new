package com.example.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Transaction {
    @Id 
    private String transactionId; 
    private LocalDateTime timestamp;
    private String type; // DEBIT, CREDIT, TRANSFER
    private Double amount;
    private Long sourceAccountId;
    private Long targetAccountId;
}