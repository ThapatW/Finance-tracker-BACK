package com.financetracker.finance_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.financetracker.finance_tracker.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}