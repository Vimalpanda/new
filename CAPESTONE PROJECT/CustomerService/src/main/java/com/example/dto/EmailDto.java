package com.example.dto;

import lombok.Data;

@Data
public class EmailDto {
	
	private String to;
    private String subject;
    private String body;
    
    public EmailDto(String to,String sub,String body) {
    	this.to=to;
    	this.subject=sub;
    	this.body=body;
    }

}
