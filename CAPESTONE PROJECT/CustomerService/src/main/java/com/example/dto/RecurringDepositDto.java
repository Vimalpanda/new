package com.example.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class RecurringDepositDto {
    private Long id;
    private Double monthlyAmount;
    private Integer tenureMonths;
    private Double interestRate;
    private LocalDate startDate;
    
    private Long customerId;
}