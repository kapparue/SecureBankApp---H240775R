package banking;

import java.io.*;
import java.util.*;

public class FileManager {
    private static final String USERS_FILE = "data/users.txt";
    private static final String ACCOUNTS_FILE = "data/accounts.txt";
    private static final String TRANSACTIONS_FILE = "data/transactions.txt";

    // Create data directory if it doesn't exist
    static {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
    }

    // ========== USER MANAGEMENT ==========
    public static void saveUser(User user) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(USERS_FILE, true))) {
            out.println(user.getUsername() + "|" + user.getHashedPassword() + "|" + user.getSalt());
        }
    }

    public static Map<String, User> loadUsers() throws IOException {
        Map<String, User> users = new HashMap<>();
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            // Create empty file if it doesn't exist
            file.createNewFile();
            return users;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] parts = line.split("\\|");
                    if (parts.length == 3) {
                        users.put(parts[0], new User(parts[0], parts[1], parts[2]));
                    }
                }
            }
        }
        return users;
    }

    // ========== ACCOUNT MANAGEMENT ==========
    public static void saveAccount(BankAccount account) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(ACCOUNTS_FILE, true))) {
            out.println(account.getAccountNumber() + "|" + account.getUsername() + "|" + account.getBalance());
        }
    }

    public static Map<String, BankAccount> loadAccounts() throws IOException {
        Map<String, BankAccount> accounts = new HashMap<>();
        File file = new File(ACCOUNTS_FILE);
        if (!file.exists()) {
            file.createNewFile();
            return accounts;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] parts = line.split("\\|");
                    if (parts.length == 3) {
                        accounts.put(parts[0], new BankAccount(parts[0], parts[1], Double.parseDouble(parts[2])));
                    }
                }
            }
        }
        return accounts;
    }

    // ========== TRANSACTION MANAGEMENT ==========
    public static void logTransaction(String username, String type, double amount, String accountNumber) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(TRANSACTIONS_FILE, true))) {
            String timestamp = java.time.LocalDateTime.now().toString();
            out.println(timestamp + "|" + username + "|" + type + "|" + amount + "|" + accountNumber);
        }
    }

    public static List<String> loadTransactions() throws IOException {
        List<String> transactions = new ArrayList<>();
        File file = new File(TRANSACTIONS_FILE);
        if (!file.exists()) {
            file.createNewFile();
            return transactions;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    transactions.add(line);
                }
            }
        }
        return transactions;
    }

    // ========== UPDATE ACCOUNT BALANCE ==========
    public static void updateAccountBalance(String accountNumber, double newBalance) throws IOException {
        Map<String, BankAccount> accounts = loadAccounts();

        // Update the specific account
        if (accounts.containsKey(accountNumber)) {
            accounts.get(accountNumber).deposit(newBalance - accounts.get(accountNumber).getBalance());
        }

        // Rewrite entire accounts file
        try (PrintWriter out = new PrintWriter(new FileWriter(ACCOUNTS_FILE))) {
            for (BankAccount account : accounts.values()) {
                out.println(account.getAccountNumber() + "|" + account.getUsername() + "|" + account.getBalance());
            }
        }
    }

    // ========== GET USER TRANSACTIONS ==========
    public static List<String> getUserTransactions(String username) throws IOException {
        List<String> userTransactions = new ArrayList<>();
        List<String> allTransactions = loadTransactions();

        for (String transaction : allTransactions) {
            String[] parts = transaction.split("\\|");
            if (parts.length >= 3 && parts[1].equals(username)) {
                userTransactions.add(transaction);
            }
        }
        return userTransactions;
    }
}