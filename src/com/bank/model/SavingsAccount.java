package com.bank.model;

import com.bank.exception.InsufficientBalanceException;

/**
 * Represents a Savings Account.
 * Enforces a minimum balance constraint.
 */
public class SavingsAccount extends Account {

    // Minimum balance required to be maintained
    private static final double MIN_BALANCE = 1000;

    /**
     * Creates a SavingsAccount with account number and initial balance.
     */
    public SavingsAccount(String accNo, double balance) {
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
     * Throws exception if minimum balance rule is violated.
     * Method is synchronized to prevent race conditions.
     */
    @Override
    public synchronized void withdraw(double amount) {
        if (balance - amount < MIN_BALANCE) {
            throw new InsufficientBalanceException("Minimum balance violated");
        }
        balance -= amount;
    }
}
