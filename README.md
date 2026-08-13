# Banking Transaction System

A console-based Banking Transaction System developed using Core Java.

## Features

- Customer account creation
- Customer login using Account Number and PIN
- Check account balance
- Deposit money
- Withdraw money
- Transfer money between accounts
- Transaction history
- Transaction ID generation
- File-based data persistence
- Admin login
- View all accounts
- Search account
- View total bank balance
- Input validation
- Custom exception handling

## Technologies Used

- Java
- Object-Oriented Programming
- Collections Framework
- Exception Handling
- File Handling
- Java I/O
- LocalDateTime

## Project Structure

```text
BankingTransactionSystem
│
├── src
│   ├── model
│   │   ├── Account.java
│   │   ├── Admin.java
│   │   ├── Bank.java
│   │   ├── Customer.java
│   │   └── Transaction.java
│   │
│   ├── service
│   │   ├── AuthenticationService.java
│   │   └── TransactionService.java
│   │
│   ├── exception
│   │   ├── AccountNotFoundException.java
│   │   ├── InsufficientBalanceException.java
│   │   └── InvalidAmountException.java
│   │
│   └── storage
│       └── FileManager.java
│
├── accounts.txt
├── transactions.txt
└── README.md
