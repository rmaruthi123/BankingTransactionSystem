package service;

import exception.AccountNotFoundException;
import model.Account;
import model.Bank;

public class AuthenticationService {

    public Account login(
            Bank bank,
            long accountNumber,
            String pin) {

        try {

            Account account =
                    bank.findAccount(accountNumber);

            if (!account.validatePin(pin)) {

                System.out.println(
                        "Invalid PIN."
                );

                return null;
            }

            System.out.println(
                    "Login successful."
            );

            System.out.println(
                    "Welcome, "
                            + account.getCustomer().getName()
            );

            return account;

        } catch (AccountNotFoundException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );

            return null;
        }
    }
}