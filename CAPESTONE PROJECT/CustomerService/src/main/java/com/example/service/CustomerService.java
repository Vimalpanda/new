package com.example.service;


import java.util.ArrayList;
import java.util.List;
import com.example.dto.EmailDto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.client.EmailClient;
import com.example.dto.AccountDto;
import com.example.dto.CustomerReturnDto;
import com.example.dto.CustomerUpdateDto;
import com.example.dto.FixedDepositDto;
import com.example.dto.LoanApplicationDto;
import com.example.dto.RecurringDepositDto;
import com.example.dto.TransactionDto;
import com.example.entity.Account;
import com.example.entity.Customer;
import com.example.entity.FixedDeposit;
import com.example.entity.LoanApplication;
import com.example.entity.RecurringDeposit;
import com.example.entity.Transaction;
import com.example.exception.InsuficientFund;
import com.example.exception.InvalidCredentials;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.AccountRepository;
import com.example.repository.CustomerRepository;
import com.example.repository.FixedDepositRepository;
import com.example.repository.LoanRepository;
import com.example.repository.RecurringDepositRepository;
import com.example.repository.TransactionRepository;

@Service
public class CustomerService {
	@Autowired
	private CustomerRepository customerRepo;
	@Autowired
	private LoanRepository loanRepo;
	@Autowired
	private AccountRepository accountRepo;
	@Autowired
	private TransactionRepository transactionRepo;
	@Autowired
	private FixedDepositRepository fdRepo;
	@Autowired
	private RecurringDepositRepository rdRepo;
	@Autowired
	private EmailClient client;
	
	
	private CustomerReturnDto convertCustomerDto(Customer c) {
		CustomerReturnDto cr = new CustomerReturnDto();
		cr.setId(c.getId());
		
		cr.setActive(c.isActive());
		cr.setEmail(c.getEmail());
		cr.setUsername(c.getUsername());
		return cr;
	}
	
	private AccountDto convertAccountDto(Account a) {
		AccountDto ar = new AccountDto();
		ar.setId(a.getId());
		ar.setCustomer(convertCustomerDto(a.getCustomer()));
		ar.setBalance(a.getBalance());
		ar.setAccountType(a.getAccountType());
		return ar;
	}
	
	private LoanApplicationDto convertLoanDto(LoanApplication l) {
		LoanApplicationDto la = new LoanApplicationDto();
		la.setAmount(l.getAmount());
		la.setCustomerId(l.getCustomerId());
		la.setDurationMonths(l.getDurationMonths());
		la.setId(l.getId());
		la.setInterestRate(l.getInterestRate());
		la.setStatus(l.getStatus());
		return la;
	}
	
	private TransactionDto convertTransactionDto(Transaction t) {
		TransactionDto td = new TransactionDto();
		td.setAmount(t.getAmount());
		td.setSourceAccountId(t.getSourceAccountId());
		td.setTargetAccountId(t.getTargetAccountId());
		td.setTimestamp(t.getTimestamp());
		td.setTransactionId(t.getTransactionId());
		td.setType(t.getType());
		return td;
	}
	
	private FixedDepositDto convertFixedDto(FixedDeposit f) {
		FixedDepositDto fd = new FixedDepositDto();
		fd.setAmount(f.getAmount());
		fd.setCustomerId(f.getCustomerId());
		fd.setId(f.getId());
		fd.setInterestRate(f.getInterestRate());
		fd.setStartDate(f.getStartDate());
		fd.setTenureMonths(f.getTenureMonths());
		return fd;
	}
	
	private RecurringDepositDto convertRecurringDepositDto(RecurringDeposit r){
        RecurringDepositDto rd = new RecurringDepositDto();
        rd.setCustomerId(r.getCustomerId());
        rd.setId(r.getId());
        rd.setInterestRate(r.getInterestRate());
        rd.setMonthlyAmount(r.getMonthlyAmount());
        rd.setStartDate(r.getStartDate());
        rd.setTenureMonths(r.getTenureMonths());
        return rd;
    }
	

	public CustomerReturnDto register(Customer c) {
		if (customerRepo.findByUsername(c.getUsername()) != null) {
			throw new InvalidCredentials("Customer with username exists");
		}
        Account acc = new Account();
        acc.setAccountType("SAVINGS");
        acc.setBalance(0.0);
        acc.setCustomer(c);
        c.setAccounts(java.util.List.of(acc));
        return convertCustomerDto(customerRepo.save(c));
      
    }

    public Customer login(String username, String password) {
        Customer c = customerRepo.findByUsername(username);
        if (c != null && c.getPassword().equals(password)) return c;
        throw new InvalidCredentials("Invalid Credentials");
    }
    
    public CustomerReturnDto updateCustomer(Long id, CustomerUpdateDto customerUpdateDTO){
        Customer c = customerRepo.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Customer not found"));
        
        if (customerUpdateDTO.getUsername() != null && !customerUpdateDTO.getUsername().isEmpty()){
            c.setUsername(customerUpdateDTO.getUsername());
        }

        if (customerUpdateDTO.getPassword() != null && !customerUpdateDTO.getPassword().isEmpty()) {
        c.setPassword(customerUpdateDTO.getPassword());
        }
        if (customerUpdateDTO.getEmail() != null && !customerUpdateDTO.getEmail().isEmpty()) {
            c.setEmail(customerUpdateDTO.getEmail());
        }
        
        return convertCustomerDto(customerRepo.save(c));
    }
    
    
    public LoanApplicationDto applyLoan(Long customerId, Double amount, Integer months, Double rate) {
        LoanApplication loan = new LoanApplication();
        loan.setCustomerId(customerId);
        loan.setAmount(amount);
        loan.setDurationMonths(months);
        loan.setInterestRate(rate);
        loan.setStatus("PENDING");
        return convertLoanDto(loanRepo.save(loan));
    }
    
    public double getCustomerBalance(Long customerId) {
        Customer c = customerRepo.findById(customerId).orElseThrow( () -> new ResourceNotFoundException("Customer not found"));
        return c.getAccounts().get(0).getBalance();
    }
    
    
    
    public void updateLoanStatus( Long loanId,  String status) {
        LoanApplication loan = loanRepo.findById(loanId).orElseThrow( () -> new ResourceNotFoundException("Loan not found"));
        loan.setStatus(status);
        loanRepo.save(loan);
    }
    
    
    public double calculateEMI(double principal, double rate, int months) {
        double r = rate / 12 / 100;
        return (principal * r * Math.pow(1 + r, months)) / (Math.pow(1 + r, months) - 1);
    }
    
    
    public TransactionDto deposit(Long accountId, Double amount){
        Account account = accountRepo.findById(accountId).orElseThrow(
            () -> new ResourceNotFoundException("Account not found")
        );

        account.setBalance(account.getBalance() + amount);
        accountRepo.save(account);

        
        Transaction t = new Transaction();
        t.setTransactionId(java.util.UUID.randomUUID().toString());
        t.setType("DEPOSIT");
        t.setAmount(amount);
        t.setSourceAccountId(accountId);
        t.setTargetAccountId(accountId);
        t.setTimestamp(java.time.LocalDateTime.now());

        return convertTransactionDto(transactionRepo.save(t));
    }

    
    public TransactionDto withdraw(Long accountId,Double amount){
        Account account = accountRepo.findById(accountId).orElseThrow(
            () -> new ResourceNotFoundException("Account not found")
        );

        if (account.getBalance() < amount){
            throw new InsuficientFund("Insufficient Funds");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepo.save(account);

        if (account.getBalance() == 0){
            try{
            	EmailDto emailReq = new EmailDto(
                        "vimalpanda68@gmail.com", //Email
                        "Clinet Balance is 0", 
                        "Clien " + accountId + "is 0"
                    );
            	client.sendEmail(emailReq);
                System.err.println("Sending email");
            }catch (Exception e){
                System.err.println("Failed to send email: " + e.getMessage());
            }
        }
        Transaction t = new Transaction();
        t.setTransactionId(java.util.UUID.randomUUID().toString());
        t.setType("WITHDRAW");
        t.setAmount(amount);
        t.setSourceAccountId(accountId);
        t.setTargetAccountId(accountId);
        t.setTimestamp(java.time.LocalDateTime.now());

        return  convertTransactionDto(transactionRepo.save(t));
    }
    
    public FixedDepositDto openFixedDeposit(Long customerId, Double amount, Integer tenure) {
        Customer c = customerRepo.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        Account savings = c.getAccounts().get(0);

        if(savings.getBalance() < amount) {
            throw new InsuficientFund("Insufficient funds to open FD");
        }

        savings.setBalance(savings.getBalance() - amount);
        accountRepo.save(savings);

        FixedDeposit fd = new FixedDeposit();
        fd.setAmount(amount);
        fd.setTenureMonths(tenure);
        fd.setInterestRate(7.5);
        fd.setStartDate(java.time.LocalDate.now());
        fd.setCustomerId(customerId);
        
        return convertFixedDto(fdRepo.save(fd));
    }


    public RecurringDepositDto openRecurringDeposit(Long customerId, Double monthlyAmount, Integer tenure) {
        Customer c = customerRepo.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        Account savings = c.getAccounts().get(0);

        if(savings.getBalance() < monthlyAmount) {
            throw new InsuficientFund("Insufficient funds for first RD installment");
        }
        
        savings.setBalance(savings.getBalance() - monthlyAmount);
        accountRepo.save(savings);

        RecurringDeposit rd = new RecurringDeposit();
        rd.setMonthlyAmount(monthlyAmount);
        rd.setTenureMonths(tenure);
        rd.setInterestRate(6.5);
        rd.setStartDate(java.time.LocalDate.now());
        rd.setCustomerId(customerId);
        
        return convertRecurringDepositDto(rdRepo.save(rd));
    }
    
    
    public TransactionDto fundTransfer(Long sourceAccountId, Long targetAccountId, double amount){
        Account account = accountRepo.findById(sourceAccountId).orElseThrow(
            () -> new ResourceNotFoundException("Account not found")
        );

        if (account.getBalance() < amount){
            throw new InsuficientFund("Insufficient Funds");
        }
        
        Account targeAccount = accountRepo.findById(targetAccountId).orElseThrow(
            () -> new ResourceNotFoundException("Account not found")
        );

        account.setBalance(account.getBalance() - amount);
        targeAccount.setBalance(targeAccount.getBalance() + amount);

        Transaction t = new Transaction();
        t.setTransactionId(java.util.UUID.randomUUID().toString());
        t.setType("TRANSFERED");
        t.setAmount(amount);
        t.setSourceAccountId(sourceAccountId);
        t.setTargetAccountId(targetAccountId);
        t.setTimestamp(java.time.LocalDateTime.now());

        return  convertTransactionDto(transactionRepo.save(t));        
    }
    
    public List<LoanApplicationDto> getAllLoans(){
    	List<LoanApplicationDto> loan = new ArrayList<>();
    	
    	for (LoanApplication l: loanRepo.findAll()) {
    		loan.add(convertLoanDto(l));
    	}
    	return loan;
    	
    }
    
    public List<FixedDepositDto> getFixedDeposits(Long customerId){
        List<FixedDeposit> fd = fdRepo.findByCustomerId(customerId);
        List<FixedDepositDto> fdd = new ArrayList<>();

        for (FixedDeposit f: fd){
            fdd.add(convertFixedDto(f));
        }

        return fdd;
    }

    public List<RecurringDepositDto> getRecurringDeposit(Long customerId){
        List<RecurringDeposit> rd = rdRepo.findByCustomerId(customerId);
        List<RecurringDepositDto> rdd = new ArrayList<>();

        for (RecurringDeposit r: rd){
            rdd.add(convertRecurringDepositDto(r));
        }

        return rdd;
    }

    public List<LoanApplicationDto> getLoandApplication(Long customerId){
        List<LoanApplication> la = loanRepo.findByCustomerId(customerId);
        List<LoanApplicationDto> lad = new ArrayList<>();
        
        for (LoanApplication l: la){
            lad.add(convertLoanDto(l));
        }
        return lad;
    }
}
