package com.financetracker.finance_tracker.controller;

// Lib imports
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import java.util.List;

// Local Imports
import com.financetracker.finance_tracker.service.TransactionService;
import com.financetracker.finance_tracker.model.Transaction;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        List<Transaction> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }

    @PostMapping
    public ResponseEntity<Transaction> createTransaction(@RequestBody Transaction transaction) {
        newTransaction = transactionService.createTransaction();
         return ResponseEntity.ok(newTransaction);
    }

}