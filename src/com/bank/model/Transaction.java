package com.bank.model;

import java.time.LocalDateTime;
/**
 * Represents a single banking transaction.
 * Stores transaction details for logging and audit purposes.
 */
public class Transaction {
    private String accountNumber;
    private String type;               // Type of transaction (DEPOSIT, WITHDRAW, TRANSFER)
    private double amount;
    private LocalDateTime timestamp;
    /**
     * Creates a transaction record with current timestamp.
     */
    public Transaction(String accountNumber, String type, double amount) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }
    /**
     * Returns transaction details in comma-separated format.
     * Used for file-based logging.
     */
    @Override
    public String toString() {
        return accountNumber + "," + type + "," + amount + "," + timestamp;
    }
}
