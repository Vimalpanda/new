package com.example.dto;

import com.example.entity.Customer;

import lombok.Data;

@Data
public class AccountDto {
	
	private Long id;
    private String accountType; 
    private Double balance;
    private CustomerReturnDto customer;

}
