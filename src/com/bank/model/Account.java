package com.bank.model;
/**
 * Abstract base class representing a generic bank account.
 * Defines common properties and behaviors for all account types.
 */
public abstract class Account {
    protected String accountNumber;
    protected double balance;
    /**
     * Initializes account with account number and opening balance.
     */
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    //Returns the account number.
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Returns the current balance.
     * Method is synchronized to ensure thread-safe read access.
     */
    public synchronized double getBalance() {
        return balance;
    }

    /**
     * Deposits the specified amount into the account.
     * Implementation differs based on account type.
     */
    public abstract void deposit(double amount);

    /**
     * Withdraws the specified amount from the account.
     * Business rules are enforced by concrete subclasses.
     */
    public abstract void withdraw(double amount);
}
