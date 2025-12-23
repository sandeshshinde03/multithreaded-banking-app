package com.bank.util;
import com.bank.model.Account;
import com.bank.model.SavingsAccount;
import com.bank.model.CurrentAccount;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for file-based persistence of account data.
 * Handles saving and loading accounts in a thread-safe manner.
 */
public class FileUtil {

    private static final String ACCOUNT_FILE = "accounts.txt";

    /**
     * Saves all accounts to a file.
     * Format:
     * accountNumber,accountType,balance
     */
    public static synchronized void saveAccounts(Map<String, Account> accounts) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ACCOUNT_FILE))) {

            for (Account acc : accounts.values()) {
                String type = acc instanceof SavingsAccount ? "SAVINGS" : "CURRENT";
                bw.write(acc.getAccountNumber() + "," + type + "," + acc.getBalance());
                bw.newLine();
            }

        } catch (IOException e) {
            System.err.println("Error while saving accounts: " + e.getMessage());
        }
    }

    /**
     * Loads accounts from file at application startup.
     * Returns a Map of accountNumber -> Account
     */
    public static synchronized Map<String, Account> loadAccounts() {

        Map<String, Account> accounts = new HashMap<>();

        File file = new File(ACCOUNT_FILE);
        if (!file.exists()) {
            return accounts;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(ACCOUNT_FILE))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");
                String accNo = data[0];
                String type = data[1];
                double balance = Double.parseDouble(data[2]);

                Account acc;
                if ("SAVINGS".equals(type)) {
                    acc = new SavingsAccount(accNo, balance);
                } else {
                    acc = new CurrentAccount(accNo, balance);
                }

                accounts.put(accNo, acc);
            }

        } catch (IOException e) {
            System.err.println("Error while loading accounts: " + e.getMessage());
        }

        return accounts;
    }
}
