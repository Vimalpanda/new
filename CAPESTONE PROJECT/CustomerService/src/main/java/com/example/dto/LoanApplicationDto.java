package com.example.dto;

import lombok.Data;

@Data
public class LoanApplicationDto {
	
	    private Long id;
	    private Double amount;
	    private Integer durationMonths;
	    private Double interestRate;
	    private String status; 
	    private Long customerId;

}
