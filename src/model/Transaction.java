package model;

import java.time.LocalDateTime;

public class Transaction {

    private long transactionId;
    private String type;
    private double amount;
    private long accountNumber;
    private double balanceAfterTransaction;
    private LocalDateTime dateTime;

    public Transaction(long transactionId,
                       String type,
                       double amount,
                       long accountNumber,
                       double balanceAfterTransaction) {

        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.dateTime = LocalDateTime.now();
    }

    public Transaction(long transactionId,
                       String type,
                       double amount,
                       long accountNumber,
                       double balanceAfterTransaction,
                       LocalDateTime dateTime) {

        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.dateTime = dateTime;
    }

    public long getTransactionId() {
        return transactionId;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public double getBalanceAfterTransaction() {
        return balanceAfterTransaction;
    }

    public void displayTransaction() {

        System.out.println(
                "Transaction ID: " + transactionId);

        System.out.println(
                "Type: " + type);

        System.out.println(
                "Amount: ₹" + amount);

        System.out.println(
                "Account Number: " + accountNumber);

        System.out.println(
                "Balance After Transaction: ₹"
                        + balanceAfterTransaction);

        System.out.println(
                "Date: " + dateTime);
    }
}