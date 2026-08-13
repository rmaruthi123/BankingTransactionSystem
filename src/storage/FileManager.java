package storage;

import model.Account;
import model.Customer;
import model.Transaction;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String ACCOUNT_FILE = "accounts.txt";
    private static final String TRANSACTION_FILE = "transactions.txt";


    // =========================
    // SAVE ACCOUNTS
    // =========================

    public void saveAccounts(List<Account> accounts) {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(ACCOUNT_FILE))) {

            for (Account account : accounts) {

                Customer customer =
                        account.getCustomer();

                writer.write(
                        account.getAccountNumber()
                                + "," + customer.getCustomerId()
                                + "," + customer.getName()
                                + "," + customer.getPhone()
                                + "," + customer.getEmail()
                                + "," + account.getBalance()
                                + "," + account.getPin()
                );

                writer.newLine();
            }

            System.out.println(
                    "Accounts saved successfully."
            );

        } catch (IOException e) {

            System.out.println(
                    "Error saving accounts: "
                            + e.getMessage()
            );
        }
    }


    // =========================
    // LOAD ACCOUNTS
    // =========================

    public List<Account> loadAccounts() {

        List<Account> accounts =
                new ArrayList<>();

        File file = new File(ACCOUNT_FILE);

        if (!file.exists()) {
            return accounts;
        }

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(ACCOUNT_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data =
                        line.split(",");

                long accountNumber =
                        Long.parseLong(data[0]);

                long customerId =
                        Long.parseLong(data[1]);

                String name = data[2];

                String phone = data[3];

                String email = data[4];

                double balance =
                        Double.parseDouble(data[5]);

                String pin = data[6];

                Customer customer =
                        new Customer(
                                customerId,
                                name,
                                phone,
                                email
                        );

                Account account =
                        new Account(
                                accountNumber,
                                customer,
                                balance,
                                pin
                        );

                accounts.add(account);
            }

        } catch (IOException |
                 NumberFormatException |
                 ArrayIndexOutOfBoundsException e) {

            System.out.println(
                    "Error loading accounts: "
                            + e.getMessage()
            );
        }

        return accounts;
    }


    // =========================
    // SAVE TRANSACTIONS
    // =========================

    public void saveTransactions(
            List<Transaction> transactions) {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(
                                     TRANSACTION_FILE))) {

            for (Transaction transaction :
                    transactions) {

                writer.write(
                        transaction.getTransactionId()
                                + "," + transaction.getType()
                                + "," + transaction.getAmount()
                                + "," + transaction.getAccountNumber()
                                + "," + transaction
                                .getBalanceAfterTransaction()
                                + "," + transaction
                                .getDateTime()
                );

                writer.newLine();
            }

            System.out.println(
                    "Transactions saved successfully."
            );

        } catch (IOException e) {

            System.out.println(
                    "Error saving transactions: "
                            + e.getMessage()
            );
        }
    }


    // =========================
    // LOAD TRANSACTIONS
    // =========================

    public List<Transaction> loadTransactions() {

        List<Transaction> transactions =
                new ArrayList<>();

        File file =
                new File(TRANSACTION_FILE);

        if (!file.exists()) {
            return transactions;
        }

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(
                                     TRANSACTION_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data =
                        line.split(",");

                long transactionId =
                        Long.parseLong(data[0]);

                String type = data[1];

                double amount =
                        Double.parseDouble(data[2]);

                long accountNumber =
                        Long.parseLong(data[3]);

                double balanceAfterTransaction =
                        Double.parseDouble(data[4]);

                LocalDateTime dateTime =
                        LocalDateTime.parse(data[5]);

                Transaction transaction =
                        new Transaction(
                                transactionId,
                                type,
                                amount,
                                accountNumber,
                                balanceAfterTransaction,
                                dateTime
                        );

                transactions.add(transaction);
            }

        } catch (IOException |
                 NumberFormatException e) {

            System.out.println(
                    "Error loading transactions: "
                            + e.getMessage()
            );
        }

        return transactions;
    }
}