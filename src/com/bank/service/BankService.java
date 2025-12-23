package com.bank.service;

import java.util.List;

public interface BankService {

    void deposit(String accNo, double amount);
    void withdraw(String accNo, double amount);
    void transfer(String fromAcc, String toAcc, double amount);
    double checkBalance(String accNo);
    List<String> getLastFiveTransactions(String accNo);

}