package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.LoanApplication;

public interface LoanRepository extends JpaRepository<LoanApplication, Long> {
	List<LoanApplication> findByCustomerId(Long customerId);
}