package banking;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SECURE BANKING APPLICATION ===");

        try {
            AuthenticationService authService = new AuthenticationService();
            User currentUser = null;

            while (currentUser == null) {
                System.out.println("\n1. Login");
                System.out.println("2. Register");
                System.out.println("3. Exit");
                System.out.print("Choose option: ");

                String choice = scanner.nextLine();
                switch (choice) {
                    case "1":
                        currentUser = authService.login();
                        break;
                    case "2":
                        currentUser = authService.register();
                        break;
                    case "3":
                        System.out.println("Thank you for using Secure Banking App!");
                        return;
                    default:
                        System.out.println("Invalid option!");
                }
            }

            BankService bankService = new BankService(currentUser.getUsername());
            boolean banking = true;

            while (banking) {
                System.out.println("\n=== BANKING DASHBOARD ===");
                System.out.println("1. View Balance");
                System.out.println("2. Deposit Funds");
                System.out.println("3. Withdraw Funds");
                System.out.println("4. Logout");
                System.out.print("Choose option: ");

                String choice = scanner.nextLine();
                switch (choice) {
                    case "1":
                        bankService.showBalance();
                        break;
                    case "2":
                        bankService.deposit();
                        break;
                    case "3":
                        bankService.withdraw();
                        break;
                    case "4":
                        banking = false;
                        System.out.println("Logged out successfully!");
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            }

        } catch (IOException e) {
            System.out.println("System error: " + e.getMessage());
        }
    }
}