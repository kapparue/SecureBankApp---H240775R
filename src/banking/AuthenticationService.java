package banking;

import java.io.IOException;
import java.util.Map;
import java.util.Scanner;

public class AuthenticationService {
    private Map<String, User> users;
    private Scanner scanner;

    public AuthenticationService() throws IOException {
        this.users = FileManager.loadUsers();
        this.scanner = new Scanner(System.in);
    }

    public User login() {
        System.out.println("\n=== LOGIN ===");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = users.get(username);
        if (user != null && SecurityUtils.validatePassword(password, user.getHashedPassword(), user.getSalt())) {
            System.out.println("Login successful!");
            return user;
        } else {
            System.out.println("Invalid username or password!");
            return null;
        }
    }

    public User register() throws IOException {
        System.out.println("\n=== REGISTER ===");
        System.out.print("Choose username: ");
        String username = scanner.nextLine();

        if (users.containsKey(username)) {
            System.out.println("Username already exists!");
            return null;
        }

        System.out.print("Choose password: ");
        String password = scanner.nextLine();

        if (password.length() < 6) {
            System.out.println("Password must be at least 6 characters long!");
            return null;
        }

        String salt = SecurityUtils.generateSalt();
        String hashedPassword = SecurityUtils.hashPassword(password, salt);

        User newUser = new User(username, hashedPassword, salt);
        FileManager.saveUser(newUser);
        users.put(username, newUser);

        System.out.println("Registration successful!");
        return newUser;
    }
}