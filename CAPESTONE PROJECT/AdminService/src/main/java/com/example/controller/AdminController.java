package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.AdminDto;
import com.example.entity.Admin;
import com.example.security.JwtService;
import com.example.service.AdminService;

@RestController
@RequestMapping("/admins")
public class AdminController {

    @Autowired
    private AdminService service;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // OPEN ENDPOINT: Create a new Admin
    @PostMapping("/register")
    public ResponseEntity<AdminDto> register(@RequestBody Admin admin) {
        // ENCRYPT PASSWORD
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        return new ResponseEntity<>(service.register(admin), HttpStatus.CREATED);
    }

    // OPEN ENDPOINT: Login to get JWT
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Admin admin) {
        Authentication authenticate = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(admin.getUsername(), admin.getPassword())
        );

        if (authenticate.isAuthenticated()) {
            // Generate Token with ADMIN Role
            String token = jwtService.generateToken(admin.getUsername(), "ROLE_ADMIN");
            return new ResponseEntity<>(token, HttpStatus.OK);
        } else {
            throw new UsernameNotFoundException("Invalid Credentials");
        }
    }
    
    // SECURE: Update Customer Status (Block/Unblock)
    @PutMapping("/customer/{id}/status")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> updateStatus(@PathVariable Long id, @RequestParam boolean isActive) {
        service.setCustomerStatus(id, isActive);
        return new ResponseEntity<>("Customer status updated to " + isActive, HttpStatus.OK);
    }
    
    // SECURE: View All Customers
    @GetMapping("/customers")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public List<Object> getAllCustomers() {
        return service.getAllCustomers();
    }
    
    // SECURE: Admin manually creating a customer
    @PostMapping("/customer/create")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Object createCustomer(@RequestBody Object customer) {
        // NOTE: In a real scenario, you should cast 'Object' to 'Customer' 
        // and encrypt the password here too!
        return service.createCustomer(customer);
    }

    // SECURE: Admin editing a customer
    @PutMapping("/customer/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Object updateCustomer(@PathVariable Long id, @RequestBody Object updateDTO) {
        return service.updateCustomer(id, updateDTO);
    }
    
    // SECURE: Loan Approval Process
    @PutMapping("/loan/process")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> processLoan(@RequestParam Long customerId, @RequestParam Long loanId, @RequestParam boolean approve) {
        return new ResponseEntity<>(service.processLoan(customerId, loanId, approve), HttpStatus.OK);
    }
    
    // SECURE: Check any user's balance
    @GetMapping("/customer/{customerId}/getbalance")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public double getBalance(@PathVariable Long customerId) {
        return service.getBalance(customerId);
    }
    
    // SECURE: View all loans in the system
    @GetMapping("/customer/loan/getall")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<Object>> getAllLoan(){
        return new ResponseEntity<>(service.getAllLoans(), HttpStatus.OK);
    }
    
    @GetMapping("/chat/{customerId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<Object>> getChatHistory(@PathVariable Long customerId){
    	return new ResponseEntity<>(service.getChatHistory(customerId),HttpStatus.OK);
    }
    
    @PostMapping("/chat/{customerId}/send")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Object> sendReply(@PathVariable Long customerId , @RequestParam String message ){
    	return new ResponseEntity<>(service.sendAdminReply(customerId, message),HttpStatus.OK);
    }
    
}