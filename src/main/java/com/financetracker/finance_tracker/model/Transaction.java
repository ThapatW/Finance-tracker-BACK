package com.financetracker.finance_tracker.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Data;

@Data
@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private BigDecimal amount;

    public enum TransactionType {
        INCOME, EXPENSE
    }
    @Enumerated(EnumType.STRING)
    private TransactionType type;

    public enum CategoryType {
        SALARY, FOOD, ENTERTAINMENT, BILLS, OTHER
    }
    @Enumerated(EnumType.STRING)
    private CategoryType category;

    private String description;

    private LocalDate date;

}