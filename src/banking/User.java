package banking;

import java.io.Serializable;
import java.time.LocalDateTime;

public class User implements Serializable {
    private String username;
    private String hashedPassword;
    private String salt;
    private LocalDateTime createdAt;

    public User(String username, String hashedPassword, String salt) {
        this.username = username;
        this.hashedPassword = hashedPassword;
        this.salt = salt;
        this.createdAt = LocalDateTime.now();
    }

    public String getUsername() { return username; }
    public String getHashedPassword() { return hashedPassword; }
    public String getSalt() { return salt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}