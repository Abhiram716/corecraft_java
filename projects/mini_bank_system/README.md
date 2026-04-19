# Mini Bank System 🏦

Mini Bank System is a small Java learning project that models basic banking operations. The project is meant to help contributors practice object-oriented programming, validation, exception handling, and service-layer design in Java.

This project is still under development. Some classes are already started, while a few service methods are placeholders waiting to be completed.

## 🎯 Project Goals

- Create and manage bank accounts.
- Support deposits and withdrawals.
- Add money transfer between accounts.
- Track transactions for account activity.
- Practice clean Java code using models, services, and custom exceptions.

## 📁 Project Structure

```text
mini_bank_system/
├── Main.java
├── README.md
├── exception/
│   └── InsufficientBalanceException.java
├── model/
│   ├── Account.java
│   └── Transaction.java
└── service/
    └── BankService.java
```

## 🧩 Main Components

### `Main.java`

Application entry point. It currently creates a `BankService` instance and can later be expanded to run sample banking operations or a menu-based console flow.

### `model/Account.java`

Represents a bank account.

Current behavior:

- Generates a unique account ID.
- Stores the account holder name.
- Stores the account balance.
- Validates account holder name.
- Prevents negative initial balances.
- Supports deposits.
- Supports withdrawals.
- Throws `InsufficientBalanceException` when withdrawal funds are not enough.

### `model/Transaction.java`

Represents a transaction record.

Planned fields:

- Account ID
- Transaction type
- Amount
- Timestamp

This class is currently a starter model and still needs its constructor and getters completed.

### `service/BankService.java`

Service class intended to manage accounts and transactions.

Planned behavior:

- Create accounts.
- Deposit money into an account.
- Withdraw money from an account.
- Transfer money between accounts.
- Fetch a single account.
- Return transaction history.

Several methods are currently placeholders and need implementation.

### `exception/InsufficientBalanceException.java`

Custom runtime exception used when an account does not have enough balance for a withdrawal.

## ✅ Current Status

Implemented:

- Account model basics
- Deposit validation
- Withdrawal validation
- Custom insufficient balance exception


## 🌱 Note

This project is intentionally small so it can be easy to understand and improve. Please keep the code beginner-friendly, readable, and respectful of the learning purpose of the repository.
