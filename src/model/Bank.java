package model;
import exception.AccountNotFoundException;
import java.util.HashMap;
import java.util.Map;

public class Bank {

    private Map<Long, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public boolean addAccount(Account account) {

        if (accounts.containsKey(account.getAccountNumber())) {
            System.out.println("Account number already exists.");
            return false;
        }

        accounts.put(
                account.getAccountNumber(),
                account
        );

        System.out.println("Account created successfully.");
        return true;
    }

    public Account findAccount(long accountNumber)
            throws AccountNotFoundException {

        Account account = accounts.get(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(
                    "Account not found: " + accountNumber
            );
        }

        return account;
    }

    public Map<Long, Account> getAccounts() {
        return accounts;
    }

    public void displayAccount(long accountNumber) {

        try {

            Account account =
                    findAccount(accountNumber);

            System.out.println(
                    "Account Number: "
                            + account.getAccountNumber()
            );

            System.out.println(
                    "Customer Name: "
                            + account.getCustomer().getName()
            );

            System.out.println(
                    "Balance: ₹"
                            + account.getBalance()
            );

        } catch (AccountNotFoundException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
    public void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("\n===== ALL ACCOUNTS =====");

        for (Account account : accounts.values()) {

            System.out.println(
                    "Account Number: "
                            + account.getAccountNumber());

            System.out.println(
                    "Customer Name: "
                            + account.getCustomer().getName());

            System.out.println(
                    "Balance: ₹"
                            + account.getBalance());

            System.out.println("-------------------------");
        }
    }
    public double getTotalBalance() {

        double total = 0;

        for (Account account : accounts.values()) {
            total += account.getBalance();
        }

        return total;
    }
}