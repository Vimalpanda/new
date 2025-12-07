package com.example.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class RecurringDeposit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double monthlyAmount;
    private Integer tenureMonths;
    private Double interestRate;
    private LocalDate startDate;
    
    private Long customerId;
}