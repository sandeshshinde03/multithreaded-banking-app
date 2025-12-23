package com.bank.service;
import com.bank.exception.*;
import com.bank.model.Account;
import com.bank.util.FileUtil;
import com.bank.util.TransactionLogger;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;

public class BankServiceImpl implements BankService {

    // Load accounts from file at startup
    private final Map<String, Account> accounts =
            new ConcurrentHashMap<>(FileUtil.loadAccounts());

    // ---------------- ADD ACCOUNT ----------------
    public void addAccount(Account account) {

        if (accounts.containsKey(account.getAccountNumber())) {
            throw new DuplicateAccountException(
                    "Account number already exists: " + account.getAccountNumber()
            );
        }

        accounts.put(account.getAccountNumber(), account);

        // Persist data
        FileUtil.saveAccounts(accounts);
    }

    // ---------------- HELPER METHOD ----------------
    private Account getAccount(String accNo) {
        Account acc = accounts.get(accNo);
        if (acc == null) {
            throw new InvalidAccountException("Account not found: " + accNo);
        }
        return acc;
    }

    // ---------------- DEPOSIT ----------------
    @Override
    public void deposit(String accNo, double amount) {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero"
            );
        }

        Account acc = getAccount(accNo);
        acc.deposit(amount);

        // Log transaction
        TransactionLogger.log(
                accNo + ",DEPOSIT," + amount + "," + LocalDateTime.now()
        );

        // Persist state
        FileUtil.saveAccounts(accounts);
    }

    // ---------------- WITHDRAW ----------------
    @Override
    public void withdraw(String accNo, double amount) {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Withdraw amount must be greater than zero"
            );
        }

        Account acc = getAccount(accNo);
        acc.withdraw(amount);

        // Log transaction
        TransactionLogger.log(
                accNo + ",WITHDRAW," + amount + "," + LocalDateTime.now()
        );

        // Persist state
        FileUtil.saveAccounts(accounts);
    }

    // ---------------- CHECK BALANCE ----------------
    @Override
    public double checkBalance(String accNo) {
        return getAccount(accNo).getBalance();
    }

    // ---------------- TRANSFER ----------------
    @Override
    public void transfer(String fromAcc, String toAcc, double amount) {

        if (amount <= 0) {
            throw new InvalidTransferAmountException(
                    "Transfer amount must be greater than zero"
            );
        }

        if (fromAcc.equals(toAcc)) {
            throw new SameAccountTransferException(
                    "Transfer between same account is not allowed"
            );
        }

        Account from = getAccount(fromAcc);
        Account to = getAccount(toAcc);

        // Thread-safe atomic transfer
        synchronized (from) {
            synchronized (to) {
                from.withdraw(amount);
                to.deposit(amount);
            }
        }

        // Log transactions (audit trail)
        TransactionLogger.log(
                fromAcc + ",TRANSFER_OUT," + amount + "," + LocalDateTime.now()
        );
        TransactionLogger.log(
                toAcc + ",TRANSFER_IN," + amount + "," + LocalDateTime.now()
        );

        // Persist updated balances
        FileUtil.saveAccounts(accounts);
    }

    public List<String> getLastFiveTransactions(String accNo) {

        // Validate account exists
        getAccount(accNo);

        return TransactionLogger.getLastTransactions(accNo, 5);
    }
}
