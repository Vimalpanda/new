package com.example.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class FixedDepositDto {

	
	private Long id;
    private Double amount;
    private Integer tenureMonths;
    private Double interestRate;
    private LocalDate startDate;
    
    
    private Long customerId;
}
