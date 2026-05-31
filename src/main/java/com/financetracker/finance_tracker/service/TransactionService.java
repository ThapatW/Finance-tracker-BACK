package com.financetracker.finance_tracker.service;

// Lib imports
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;

// Local imports
import com.financetracker.finance_tracker.repository.TransactionRepository;
import com.financetracker.finance_tracker.model.Transaction;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction createTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public Transaction updateTransaction(Long  id, Transaction transaction) {
        transaction.setId(id);
        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(Long  id) {
        transactionRepository.deleteById(id);
    }

}