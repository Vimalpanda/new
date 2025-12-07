package com.example.controller;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.dto.*;
import com.example.entity.*;
import com.example.repository.CustomerRepository;
import com.example.repository.LoanRepository;
import com.example.service.CustomerService;
import com.example.security.JwtService; 

@RestController
@RequestMapping("/customers")
public class CustomerController {
    
    @Autowired
    private CustomerService service;
    
    @Autowired
    private CustomerRepository customerRepo;
    
    @Autowired
    private LoanRepository loanRepo;

    // SECURITY DEPENDENCIES
    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // PUBLIC ENDPOINT
    @PostMapping("/register")
    public ResponseEntity<CustomerReturnDto> register(@RequestBody Customer customer) {
        // CRITICAL: We must hash the password before saving, or login will fail.
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        return new ResponseEntity<>(service.register(customer), HttpStatus.CREATED);
    }

    // PUBLIC ENDPOINT - MODIFIED FOR JWT
    @PostMapping("/login")
public ResponseEntity<Map<String, Object>> login(@RequestBody Customer loginRequest) {
    Authentication authenticate = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
    );

    if (authenticate.isAuthenticated()) {
        // 1. Generate Token
        String token = jwtService.generateToken(loginRequest.getUsername(), "ROLE_CUSTOMER");
        
        // 2. Fetch User Details (to send to frontend)
        Customer customer = customerRepo.findByUsername(loginRequest.getUsername());
        
        // 3. Construct Response
        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("id", customer.getId());
        response.put("username", customer.getUsername());
        List<Account> account = customer.getAccounts();
        response.put("accountId", (account.get(0).getId())); 
        // response.put("accountId", account)
        // assuming you have a list of accounts, send the first one's ID for default operations
        // If your Customer entity has @OneToMany accounts, fetch it here.
        // For now, we will let the frontend fetch balance separately if needed.
        
        return new ResponseEntity<>(response, HttpStatus.OK);
    } else {
        throw new UsernameNotFoundException("Invalid Credentials");
    }
}

    // ADMIN ONLY - As per your requirement
    @PutMapping("/{customerId}/status")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void updateCustomerStatus(@PathVariable Long customerId, @RequestParam boolean isActive) {
        Customer c = customerRepo.findById(customerId).orElseThrow();
        c.setActive(isActive); 
        customerRepo.save(c);
    }

    // ADMIN ONLY
    @GetMapping("/all")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public List<Customer> getAll() {
        return customerRepo.findAll();
    }
    
    // CUSTOMER ONLY
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<CustomerReturnDto> updateProfile(@PathVariable Long id, @RequestBody CustomerUpdateDto dto) {
        return new ResponseEntity<>(service.updateCustomer(id, dto), HttpStatus.OK);
    }

    // ADMIN ONLY - Admin creating a customer manually
    @PostMapping("/create")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<CustomerReturnDto> createByAdmin(@RequestBody Customer customer) {
        customer.setPassword(passwordEncoder.encode(customer.getPassword())); // Encode here too
        return new ResponseEntity<>(service.register(customer), HttpStatus.CREATED);
    }
    
    // CUSTOMER ONLY
    @PostMapping("/{customerId}/loan")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<LoanApplicationDto> applyLoan(@PathVariable Long customerId, @RequestBody LoanApplication loan) {
        return new ResponseEntity<>(service.applyLoan(customerId, loan.getAmount(), loan.getDurationMonths(), loan.getInterestRate()), HttpStatus.OK);
    }
    
    // PUBLIC or CUSTOMER (Utility)
    @GetMapping("/emi-calculator")
    public Double calculateEMI(@RequestParam Double amount, @RequestParam Double rate, @RequestParam Integer months) {
        return service.calculateEMI(amount, rate, months);
    }
    
    // CUSTOMER or ADMIN
    @GetMapping("/accounts/{customerId}/balance")
    @PreAuthorize("hasAnyRole('ROLE_CUSTOMER', 'ROLE_ADMIN')")
    public Double getCustomerBalance(@PathVariable Long customerId) {
        return service.getCustomerBalance(customerId);
    }

    // CUSTOMER ONLY
    @PostMapping("/{accountId}/deposit")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<TransactionDto> deposit(@PathVariable Long accountId, @RequestParam Double amount) {
        return new ResponseEntity<>(service.deposit(accountId, amount), HttpStatus.OK);
    }

    // CUSTOMER ONLY
    @PostMapping("/{accountId}/withdraw")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<TransactionDto> withdraw(@PathVariable Long accountId, @RequestParam Double amount) {
        return new ResponseEntity<>(service.withdraw(accountId, amount), HttpStatus.OK);
    }
    
    // ADMIN ONLY
    @PutMapping("/loan/{loanId}/status")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void updateLoanStatus(@PathVariable Long loanId, @RequestParam String status) {
        service.updateLoanStatus(loanId, status);
    }
    
    // CUSTOMER ONLY
    @PostMapping("/{customerId}/investment/fd")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<FixedDepositDto> openFD(@PathVariable Long customerId, @RequestBody FixedDeposit fdRequest) {
        return new ResponseEntity<>(service.openFixedDeposit(customerId, fdRequest.getAmount(), fdRequest.getTenureMonths()), HttpStatus.OK);
    }

    // CUSTOMER ONLY
    @PostMapping("/{customerId}/investment/rd")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<RecurringDepositDto> openRD(@PathVariable Long customerId, @RequestBody RecurringDeposit rdRequest) {
        return new ResponseEntity<>(service.openRecurringDeposit(customerId, rdRequest.getMonthlyAmount(), rdRequest.getTenureMonths()), HttpStatus.OK);
    }
    
    // CUSTOMER ONLY
    @PostMapping("/{accountId}/fundtransfer")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<TransactionDto> fundtransfer(@PathVariable Long accountId, @RequestParam Long targetAcountId, @RequestParam double amount){
        return new ResponseEntity<>(service.fundTransfer(accountId, targetAcountId, amount), HttpStatus.OK);
    }
    
    // ADMIN ONLY (Seeing all loans)
    @GetMapping("/loans/all")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<LoanApplicationDto>> getAllLoan(){
        return new ResponseEntity<>(service.getAllLoans(), HttpStatus.OK);
    }

    @GetMapping("/{customerId}/investments/fd")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<List<FixedDepositDto>> getFixedDeposit(@PathVariable Long customerId){
        return new ResponseEntity<>(service.getFixedDeposits(customerId), HttpStatus.OK);
    }

    @GetMapping("/{customerId}/investments/rd")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<List<RecurringDepositDto>> getRecurringDeposit(@PathVariable Long customerId){
        return new ResponseEntity<>(service.getRecurringDeposit(customerId), HttpStatus.OK);
    }

    @GetMapping("/{customerId}/loans")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<List<LoanApplicationDto>> getMyLoans(@PathVariable Long customerId){
        return new ResponseEntity<>(service.getLoandApplication(customerId), HttpStatus.OK);
    }
}