import model.Account;
import model.Bank;
import model.Customer;
import service.AuthenticationService;
import service.TransactionService;
import storage.FileManager;
import java.util.ArrayList;
import model.Admin;
import exception.AccountNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FileManager fileManager = new FileManager();
        Bank bank = new Bank();
        Admin admin =
                new Admin("admin", "admin123");
        TransactionService transactionService =
                new TransactionService();

        AuthenticationService authenticationService =
                new AuthenticationService();



        for (Account account : fileManager.loadAccounts()) {
            bank.addAccount(account);
        }

        transactionService.loadTransactions(
                fileManager.loadTransactions()
        );
        fileManager.saveAccounts(
                new ArrayList<>(bank.getAccounts().values())
        );
        fileManager.saveTransactions(
                transactionService.getTransactions()
        );
        boolean running = true;

        while (running) {

            System.out.println("\n==============================");
            System.out.println("   BANKING TRANSACTION SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Create Account");
            System.out.println("2. Customer Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.println("==============================");

            int choice = readInt(sc, "Enter choice: ");

            switch (choice) {

                case 1:


                    long customerId =
                            readLong(sc, "Customer ID: ");
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    long accountNumber =
                            readLong(sc, "Account Number: ");

                    double initialDeposit =
                            readDouble(sc, "Initial Deposit: ");

                    System.out.print("Create PIN: ");
                    String pin = sc.next();

                    Customer customer =
                            new Customer(
                                    customerId,
                                    name,
                                    phone,
                                    email
                            );

                    try {

                        Account account =
                                new Account(
                                        accountNumber,
                                        customer,
                                        initialDeposit,
                                        pin
                                );

                        bank.addAccount(account);

                    } catch (IllegalArgumentException e) {

                        System.out.println(
                                "Account creation failed: "
                                        + e.getMessage()
                        );
                    }

                    break;

                case 2:


                    long loginAccountNumber =
                            readLong(sc, "Account Number: ");
                    System.out.print("PIN: ");
                    String loginPin = sc.next();

                    Account loggedInAccount =
                            authenticationService.login(
                                    bank,
                                    loginAccountNumber,
                                    loginPin
                            );

                    if (loggedInAccount != null) {

                        boolean loggedIn = true;

                        while (loggedIn) {

                            System.out.println(
                                    "\n===== ACCOUNT MENU =====");

                            System.out.println(
                                    "1. Check Balance");

                            System.out.println(
                                    "2. Deposit");

                            System.out.println(
                                    "3. Withdraw");

                            System.out.println(
                                    "4. Transfer Money");

                            System.out.println(
                                    "5. Transaction History");

                            System.out.println(
                                    "6. Logout");

                            System.out.print(
                                    "Enter choice: ");

                            int accountChoice =
                                    readInt(sc, "Enter choice: ");
                            switch (accountChoice) {

                                case 1:

                                    System.out.println(
                                            "Balance: ₹"
                                                    + loggedInAccount
                                                    .getBalance());

                                    break;

                                case 2:

                                    System.out.print(
                                            "Enter amount: ");

                                    double depositAmount =
                                            sc.nextDouble();

                                    transactionService.deposit(
                                            loggedInAccount,
                                            depositAmount
                                    );

                                    break;

                                case 3:

                                    System.out.print(
                                            "Enter amount: ");

                                    double withdrawAmount =
                                            sc.nextDouble();

                                    transactionService.withdraw(
                                            loggedInAccount,
                                            withdrawAmount
                                    );

                                    break;

                                case 4:

                                    long receiverNumber =
                                            readLong(sc, "Receiver Account: ");

                                    try {

                                        Account receiver =
                                                bank.findAccount(receiverNumber);

                                        double transferAmount =
                                                readDouble(
                                                        sc,
                                                        "Transfer Amount: "
                                                );

                                        transactionService.transfer(
                                                loggedInAccount,
                                                receiver,
                                                transferAmount
                                        );

                                    } catch (AccountNotFoundException e) {

                                        System.out.println(
                                                "Error: " + e.getMessage()
                                        );
                                    }

                                    break;

                                case 5:

                                    transactionService
                                            .showTransactionHistory(
                                                    loggedInAccount
                                                            .getAccountNumber()
                                            );

                                    break;

                                case 6:

                                    loggedIn = false;

                                    System.out.println(
                                            "Logged out successfully.");

                                    break;

                                default:

                                    System.out.println(
                                            "Invalid choice.");
                            }
                        }
                    }

                    break;
                case 3:

                    System.out.print("Admin Username: ");
                    String adminUsername = sc.next();

                    System.out.print("Admin Password: ");
                    String adminPassword = sc.next();

                    if (admin.login(adminUsername, adminPassword)) {

                        System.out.println("Admin login successful.");

                        boolean adminRunning = true;

                        while (adminRunning) {

                            System.out.println(
                                    "\n===== ADMIN MENU =====");

                            System.out.println("1. View All Accounts");
                            System.out.println("2. Search Account");
                            System.out.println("3. Total Bank Balance");
                            System.out.println("4. Logout");

                            System.out.print("Enter choice: ");

                            int adminChoice = sc.nextInt();

                            switch (adminChoice) {

                                case 1:

                                    bank.displayAllAccounts();

                                    break;

                                case 2:

                                    System.out.print(
                                            "Enter Account Number: ");

                                    long searchAccount =
                                            sc.nextLong();

                                    bank.displayAccount(
                                            searchAccount);

                                    break;

                                case 3:

                                    System.out.println(
                                            "Total Bank Balance: ₹"
                                                    + bank.getTotalBalance());

                                    break;

                                case 4:

                                    adminRunning = false;

                                    System.out.println(
                                            "Admin logged out.");

                                    break;

                                default:

                                    System.out.println(
                                            "Invalid choice.");
                            }
                        }

                    } else {

                        System.out.println(
                                "Invalid admin credentials.");
                    }

                    break;
                case 4:

                    fileManager.saveAccounts(
                            new ArrayList<>(bank.getAccounts().values())
                    );
                    fileManager.saveTransactions(
                            transactionService.getTransactions()
                    );

                    running = false;

                    System.out.println(
                            "Thank you for using Banking Transaction System."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice.");
            }
        }

        sc.close();
    }
    private static long readLong(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextLong()) {
                return sc.nextLong();
            }

            System.out.println(
                    "Invalid input. Please enter numbers only."
            );

            sc.next();
        }
    }
    private static double readDouble(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextDouble()) {
                return sc.nextDouble();
            }

            System.out.println(
                    "Invalid amount. Please enter a number."
            );

            sc.next();
        }
    }
    private static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                return sc.nextInt();
            }

            System.out.println(
                    "Invalid choice. Please enter a number."
            );

            sc.next();
        }
    }
}