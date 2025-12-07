package com.example.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountType; // SAVINGS, CURRENT, LOAN, RECURRING_DEPOSIT
    private Double balance;
    
    @ManyToOne
    @JoinColumn(name = "customer_id")
    @JsonIgnore
    @ToString.Exclude
    private Customer customer;
}