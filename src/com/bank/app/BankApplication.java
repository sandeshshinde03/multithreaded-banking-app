package com.bank.app;

import com.bank.model.*;
import com.bank.service.BankServiceImpl;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Entry point of the Banking Application.
 * This class acts as a Command-Line Interface (CLI) for user interaction.
 * All business logic is delegated to the service layer (BankServiceImpl).
 */
public class BankApplication {


    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        /*
         * Create service object.
         * BankServiceImpl internally loads account data from file (persistence).
         */
        BankServiceImpl bank = new BankServiceImpl();

        int choice;

        // Menu-driven loop continues until user selects Exit (0)
        do {
            showMenu();
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> createAccount(bank);
                    case 2 -> deposit(bank);
                    case 3 -> withdraw(bank);
                    case 4 -> transfer(bank);
                    case 5 -> checkBalance(bank);
                    case 6 -> multithreadedDemo(bank);
                    case 7 -> viewLastTransactions(bank);
                    case 0 -> System.out.println("Exiting application...");
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                // All business-rule and validation errors are handled here
                System.out.println("ERROR: " + e.getMessage());
            }

        } while (choice != 0);
    }

    /**
     * Displays the main menu options to the user.
     */
    private static void showMenu() {
        System.out.println("\n===== BANK MENU =====");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Check Balance");
        System.out.println("6. Multithreading Stress Test");
        System.out.println("7. View Last 5 Transactions");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    /**
     * Creates a new bank account.
     * Account uniqueness and validation are handled in service layer.
     */
    private static void createAccount(BankServiceImpl bank) {

        System.out.print("Enter Account No: ");
        String accNo = sc.next();

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        System.out.print("Account Type (1-Savings / 2-Current): ");
        int type = sc.nextInt();

        // Polymorphism: Account reference pointing to subclass object
        Account acc = (type == 1)
                ? new SavingsAccount(accNo, bal)
                : new CurrentAccount(accNo, bal);

        bank.addAccount(acc);
        System.out.println("Account created successfully");
    }

    /**
     * Handles deposit operation.
     * Amount validation and persistence are managed by service layer.
     */
    private static void deposit(BankServiceImpl bank) {

        System.out.print("Account No: ");
        String accNo = sc.next();

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        bank.deposit(accNo, amt);
        System.out.println("Deposit successful");
    }

    /**
     * Handles withdraw operation.
     * Business rules like minimum balance are enforced in model/service layer.
     */
    private static void withdraw(BankServiceImpl bank) {

        System.out.print("Account No: ");
        String accNo = sc.next();

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        bank.withdraw(accNo, amt);
        System.out.println("Withdraw successful");
    }

    /**
     * Transfers money from one account to another.
     * Prevents self-transfer and invalid amounts via service layer validation.
     */
    private static void transfer(BankServiceImpl bank) {

        System.out.print("From Account: ");
        String from = sc.next();

        System.out.print("To Account: ");
        String to = sc.next();

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        bank.transfer(from, to, amt);
        System.out.println("Transfer successful");
    }

    /**
     * Displays the current balance of a given account.
     */
    private static void checkBalance(BankServiceImpl bank) {

        System.out.print("Account No: ");
        String accNo = sc.next();

        System.out.println("Balance: " + bank.checkBalance(accNo));
    }

    /**
     * Demonstrates multithreading and synchronization.
     * Multiple threads perform deposit and withdraw on same account.
     * Final balance proves thread safety and race-condition prevention.
     */
    private static void multithreadedDemo(BankServiceImpl bank) {

        System.out.println("Running multithreaded stress test...");

        // Thread pool to manage concurrent tasks efficiently
        ExecutorService executor = Executors.newFixedThreadPool(10);

        /**
         * Simulate concurrent deposits and withdrawals
         * This loop simulates concurrent users by submitting deposit and withdrawal tasks to a thread pool.
         * Since both operations target the same account, it creates a race condition scenario.
         * The correct final balance proves that synchronization is implemented properly
         */
        for (int i = 0; i < 100; i++) {
            executor.submit(() -> bank.deposit("101", 10));
            executor.submit(() -> bank.withdraw("101", 10));
        }

        executor.shutdown();

        // Wait until all threads finish execution
        while (!executor.isTerminated()) {
            // busy wait
        }

        System.out.println("Final Balance (Thread-safe): "
                + bank.checkBalance("101"));
    }

    private static void viewLastTransactions(BankServiceImpl bank) {

        System.out.print("Enter Account No: ");
        String accNo = sc.next();

        var transactions = bank.getLastFiveTransactions(accNo);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("Last 5 Transactions:");
        for (String t : transactions) {
            System.out.println(t);
        }
    }

}
