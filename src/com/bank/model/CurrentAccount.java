package com.bank.model;

import com.bank.exception.InsufficientBalanceException;

/**
 * Represents a Current Account.
 * Allows withdrawal only if sufficient balance is available.
 */
public class CurrentAccount extends Account {

    /**
     * Creates a CurrentAccount with account number and initial balance.
     */
    public CurrentAccount(String accNo, double balance) {
        super(accNo, balance);
    }

    /**
     * Deposits amount into the account.
     * Method is synchronized to ensure thread safety.
     */
    @Override
    public synchronized void deposit(double amount) {
        balance += amount;
    }

    /**
     * Withdraws amount from the account.
     * Throws exception if balance is insufficient.
     * Method is synchronized to prevent race conditions.
     */
    @Override
    public synchronized void withdraw(double amount) {
        if (balance < amount) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        balance -= amount;
    }
}
