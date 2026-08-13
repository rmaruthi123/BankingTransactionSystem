package service;

import model.Account;
import model.Transaction;

import java.util.ArrayList;
import java.util.List;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;

public class TransactionService {

    private List<Transaction> transactions;
    private long transactionCounter;

    public TransactionService() {
        transactions = new ArrayList<>();
        transactionCounter = 100001;
    }

    public void deposit(Account account, double amount) {

        try {

            account.deposit(amount);

            Transaction transaction =
                    new Transaction(
                            transactionCounter++,
                            "DEPOSIT",
                            amount,
                            account.getAccountNumber(),
                            account.getBalance()
                    );

            transactions.add(transaction);

            System.out.println("Deposit successful.");
            System.out.println(
                    "Transaction ID: "
                            + transaction.getTransactionId()
            );

        } catch (InvalidAmountException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    public void withdraw(Account account, double amount) {

        try {

            account.withdraw(amount);

            Transaction transaction =
                    new Transaction(
                            transactionCounter++,
                            "WITHDRAW",
                            amount,
                            account.getAccountNumber(),
                            account.getBalance()
                    );

            transactions.add(transaction);

            System.out.println("Withdrawal successful.");
            System.out.println(
                    "Transaction ID: "
                            + transaction.getTransactionId()
            );

        } catch (InvalidAmountException |
                 InsufficientBalanceException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
    public void transfer(Account fromAccount,
                         Account toAccount,
                         double amount) {
        if (amount <= 0) {

            System.out.println(
                    "Transfer amount must be greater than zero."
            );

            return;
        }
        if (fromAccount.getAccountNumber()
                == toAccount.getAccountNumber()) {

            System.out.println(
                    "Cannot transfer money to the same account."
            );

            return;
        }

        try {

            fromAccount.withdraw(amount);
            toAccount.deposit(amount);

            Transaction senderTransaction =
                    new Transaction(
                            transactionCounter++,
                            "TRANSFER_SENT",
                            amount,
                            fromAccount.getAccountNumber(),
                            fromAccount.getBalance()

                    );

            Transaction receiverTransaction =
                    new Transaction(
                            transactionCounter++,
                            "TRANSFER_RECEIVED",
                            amount,
                            toAccount.getAccountNumber(),
                            toAccount.getBalance()
                    );

            transactions.add(senderTransaction);
            transactions.add(receiverTransaction);

            System.out.println("Transfer successful.");

            System.out.println(
                    "₹" + amount
                            + " transferred from "
                            + fromAccount.getAccountNumber()
                            + " to "
                            + toAccount.getAccountNumber()
            );

        } catch (InvalidAmountException |
                 InsufficientBalanceException e) {

            System.out.println(
                    "Transfer failed: "
                            + e.getMessage()
            );
        }
    }

    public void showTransactionHistory(long accountNumber) {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        boolean found = false;

        for (Transaction transaction : transactions) {

            if (transaction.getAccountNumber()
                    == accountNumber) {

                transaction.displayTransaction();

                System.out.println(
                        "----------------------------"
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No transactions found."
            );
        }
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void loadTransactions(List<Transaction> loadedTransactions) {

        transactions.addAll(loadedTransactions);

        for (Transaction transaction : loadedTransactions) {

            if (transaction.getTransactionId()
                    >= transactionCounter) {

                transactionCounter =
                        transaction.getTransactionId() + 1;
            }
        }
    }
}