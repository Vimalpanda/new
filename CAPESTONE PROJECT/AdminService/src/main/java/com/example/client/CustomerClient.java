package com.example.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "CustomerService") 
public interface CustomerClient {

    @PutMapping("/customers/{customerId}/status")
    void updateCustomerStatus(@PathVariable Long customerId, @RequestParam boolean isActive);
    
    @GetMapping("/customers/all")
    List<Object> getAllCustomers();
    
    @PostMapping("/customers/create")
    Object createCustomer(@RequestBody Object customer);
    
    @PutMapping("/customers/{id}")
    Object updateCustomer(@PathVariable Long id, @RequestBody Object dto);
    
    @PutMapping("/customers/loan/{loanId}/status")
    void updateLoanStatus(@PathVariable Long loanId, @RequestParam String status);
    
    @GetMapping("/customers/accounts/{customerId}/balance")
    Double getCustomerBalance(@PathVariable Long customerId);
    
    @GetMapping("/customers/loans/all")
    List<Object> getAllLoans();
    
    @GetMapping("/chat/{customerId}")
    List<Object> getChatHistory(@PathVariable Long customerId);

    @PostMapping("chat/{customerId}/admin-reply")
    Object sendAdminReply(@PathVariable Long customerId, @RequestParam String message);

    
}
