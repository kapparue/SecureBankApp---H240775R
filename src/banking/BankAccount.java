package banking;

import java.io.Serializable;
import java.time.LocalDateTime;

public class BankAccount implements Serializable {
    private String accountNumber;
    private String username;
    private double balance;
    private LocalDateTime createdAt;

    public BankAccount(String accountNumber, String username, double initialBalance) {
        this.accountNumber = accountNumber;
        this.username = username;
        this.balance = initialBalance;
        this.createdAt = LocalDateTime.now();
    }

    public synchronized boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    public synchronized boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getUsername() { return username; }
    public double getBalance() { return balance; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}