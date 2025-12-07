package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.AppUser;
import com.example.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import com.example.demo.dto.UserRequestDTO;

@RestController
@RequiredArgsConstructor
public class UserController {
	
	
	private final UserRepository userRepository;

	
	private final PasswordEncoder passwordEncoder;
	
	@GetMapping("/public/welcome")
	public String getWelcome()
	{
			
		return "Welome to our Hotel";
	}
	
	
	
	
	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody UserRequestDTO userRequest)
	{
		
		if(userRepository.findByUsername(userRequest.getUsername()).isPresent())
				
				{
					return ResponseEntity.status(409).body("User already Exist");
				}
		
		AppUser user = new AppUser();
		
		user.setUsername(userRequest.getUsername());
		user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
		
		user.setRole(userRequest.getRole() != null ? "ROLE_" + userRequest.getRole().toUpperCase() : "ROLE_USER");
		
		userRepository.save(user);
		
		return ResponseEntity.status(201).body("User Registered Successfully");
		
	}
	
	@GetMapping("/api/user/userinfo")
	public String getVoucher()
	{
			
		return "Your voucher code is generated:";
	}
	
	@GetMapping("/api/admin/admininfo")
	public String getUserInfo()
	{
			
		return "admin dashboard will get open";
	}
	

}