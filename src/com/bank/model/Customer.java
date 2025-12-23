package com.bank.model;
/**
 * Represents a bank customer.
 * Each customer is associated with a single bank account.
 */
public class Customer {
    private String customerId;
    private String name;
    private Account account;
    /**
     * Creates a customer with ID, name, and associated account.
     */
    public Customer(String customerId, String name, Account account) {
        this.customerId = customerId;
        this.name = name;
        this.account = account;
    }
    /**
     * Returns the account associated with the customer.
     */
    public Account getAccount() {
        return account;
    }
}
