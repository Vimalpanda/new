package com.example.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class FixedDeposit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double amount;
    private Integer tenureMonths;
    private Double interestRate;
    private LocalDate startDate;
    
    
    private Long customerId;
}