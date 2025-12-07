package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.entity.RecurringDeposit;
import java.util.List;

public interface RecurringDepositRepository extends JpaRepository<RecurringDeposit, Long> {
    List<RecurringDeposit> findByCustomerId(Long customerId);
}