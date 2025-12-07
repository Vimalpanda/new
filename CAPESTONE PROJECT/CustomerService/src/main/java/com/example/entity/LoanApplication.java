package com.example.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class LoanApplication {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double amount;
    private Integer durationMonths;
    private Double interestRate;
    private String status; // PENDING, APPROVED, REJECTED
    private Long customerId;
}