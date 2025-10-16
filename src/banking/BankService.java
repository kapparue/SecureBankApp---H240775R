package banking;

import java.io.*;
import java.util.*;

public class BankService {
    private Map<String, BankAccount> accounts;
    private Scanner scanner;
    private String currentUser;

    public BankService(String currentUser) throws IOException {
        this.accounts = FileManager.loadAccounts();
        this.scanner = new Scanner(System.in);
        this.currentUser = currentUser;

        if (!userHasAccount(currentUser)) {
            createAccount(currentUser);
        }
    }

    private boolean userHasAccount(String username) {
        for (BankAccount account : accounts.values()) {
            if (account.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    private void createAccount(String username) throws IOException {
        String accountNumber = SecurityUtils.generateAccountNumber();
        BankAccount newAccount = new BankAccount(accountNumber, username, 0.0);
        FileManager.saveAccount(newAccount);
        accounts.put(accountNumber, newAccount);
        System.out.println("New account created: " + accountNumber);
    }

    public void showBalance() {
        BankAccount account = getUserAccount();
        if (account != null) {
            System.out.printf("Account Balance: $%.2f%n", account.getBalance());
        }
    }

    public void deposit() throws IOException {
        BankAccount account = getUserAccount();
        if (account == null) return;

        System.out.print("Enter deposit amount: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (amount > 0 && account.deposit(amount)) {
                FileManager.logTransaction(currentUser, "DEPOSIT", amount, account.getAccountNumber());
                updateAccountFile();
                System.out.printf("Successfully deposited $%.2f%n", amount);
            } else {
                System.out.println("Invalid deposit amount!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
        }
    }

    public void withdraw() throws IOException {
        BankAccount account = getUserAccount();
        if (account == null) return;

        System.out.print("Enter withdrawal amount: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (amount > 0 && account.withdraw(amount)) {
                FileManager.logTransaction(currentUser, "WITHDRAW", amount, account.getAccountNumber());
                updateAccountFile();
                System.out.printf("Successfully withdrew $%.2f%n", amount);
            } else {
                System.out.println("Invalid withdrawal amount or insufficient funds!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
        }
    }

    private BankAccount getUserAccount() {
        for (BankAccount account : accounts.values()) {
            if (account.getUsername().equals(currentUser)) {
                return account;
            }
        }
        return null;
    }

    private void updateAccountFile() throws IOException {
        // Rewrite entire accounts file with current balances
        try (PrintWriter out = new PrintWriter(new FileWriter("data/accounts.txt"))) {
            for (BankAccount account : accounts.values()) {
                out.println(account.getAccountNumber() + "|" + account.getUsername() + "|" + account.getBalance());
            }
        }
    }
}