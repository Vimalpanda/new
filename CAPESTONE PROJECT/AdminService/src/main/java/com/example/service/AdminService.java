package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.client.CustomerClient;
import com.example.dto.AdminDto;
import com.example.entity.Admin;
import com.example.exception.InvalidCredentials;
import com.example.repository.AdminRepository;


@Service
public class AdminService {
	
	@Autowired
	private AdminRepository adminRepo;
	@Autowired
	private CustomerClient  customerClient;
	
	
	private AdminDto convertToAdminDto(Admin admin){
        AdminDto ad = new AdminDto();
        ad.setId(admin.getId());
        ad.setUsername(admin.getUsername());
        return ad;
    }
	
	public AdminDto register(Admin admin) {
		if (adminRepo.findByUsername(admin.getUsername()) != null) {
			throw new InvalidCredentials("Admin with username exists");
		}
        return convertToAdminDto(adminRepo.save(admin));
    }

    public AdminDto login(String username, String password) {
        Admin a = adminRepo.findByUsername(username);
        if (a != null && a.getPassword().equals(password)) return convertToAdminDto(a);
        throw new InvalidCredentials("Invalid Admin Credentials");
    }
    
    public void setCustomerStatus(Long customerId, boolean isActive) {
        customerClient.updateCustomerStatus(customerId, isActive);
    }
    
    public List<Object> getAllCustomers() {
        return customerClient.getAllCustomers();
    }
    
    public Object createCustomer(@RequestBody Object customer) {
        return customerClient.createCustomer(customer);
    }

    public Object updateCustomer(@PathVariable Long id, @RequestBody Object updateDTO) {
        return customerClient.updateCustomer(id, updateDTO);
    }
    
   
    
    
    public String processLoan(Long customerId, Long loanId, boolean approve) {
        String status = "APPROVED";
        if (!approve){
            status = "REJECTED";
        }
        
        customerClient.updateLoanStatus(loanId, status);
        
        return "Loan " + status ;
    }
    
    public double getBalance(Long customerId) {
    	
    	return customerClient.getCustomerBalance(customerId);

    }
    
    
    public List<Object> getAllLoans() { return customerClient.getAllLoans(); }
    
    public List<Object> getChatHistory( Long customerId){
    	return customerClient.getChatHistory(customerId);
    	
    }
    
    public  Object sendAdminReply( Long customerId, String message) {
    	return customerClient.sendAdminReply(customerId,message);
    	
    }
}
