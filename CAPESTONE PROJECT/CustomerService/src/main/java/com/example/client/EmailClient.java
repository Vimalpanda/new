package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(name = "SpringNotification") 
public interface EmailClient {
	
	@PostMapping("/email/send")
	String sendEmail(@RequestBody Object  request) ;
	

}
