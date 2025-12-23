# Multithreaded Banking Application (Core Java)

A **Core Java–based multithreaded banking application** that simulates real-world banking operations with a strong emphasis on **concurrency control, thread safety, clean architecture, and file-based persistence**.

The application is backend-focused and uses a **command-line interface (CLI)** for interaction.

---

## 🚀 Features

- Create bank accounts with **duplicate account prevention**
- Deposit and withdraw funds with strict validation
- Fund transfer between accounts (**self-transfer not allowed**)
- **Thread-safe transaction handling** using synchronized methods and blocks
- **Concurrent transaction simulation** using `ExecutorService`
- Savings accounts with **minimum balance enforcement**
- Validation for **zero or negative transactions**
- **File-based persistence** (account data survives application restart)
- **Transaction logging** with timestamp for audit purposes
- View the **last 5 transactions** for a specific account

---

## 🛠 Tech Stack

- **Java (Core Java, Java 8+)**
- Multithreading (`Thread`, `Runnable`, `ExecutorService`)
- Synchronization (`synchronized`, intrinsic locks)
- Java Collections Framework
- File I/O (serialization / buffered streams)
- Command-Line Interface (CLI)

---

## 🔐 Concurrency & Thread Safety

- Account balance updates are protected using synchronized methods
- Fund transfers are performed atomically to avoid race conditions
- `ExecutorService` is used to simulate multiple concurrent transactions
- File persistence operations are thread-safe to maintain data integrity

