package com.example.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.FixedDeposit;

import java.util.List;

public interface FixedDepositRepository extends JpaRepository<FixedDeposit, Long> {
    List<FixedDeposit> findByCustomerId(Long customerId);
}