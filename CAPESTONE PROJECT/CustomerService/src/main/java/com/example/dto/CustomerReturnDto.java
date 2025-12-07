package com.example.dto;

import java.util.List;

import com.example.entity.Account;

import lombok.Data;

@Data
public class CustomerReturnDto {
	
	private Long id;
    private String username;
    private String email;
    
    private boolean isActive = true;
   

}
