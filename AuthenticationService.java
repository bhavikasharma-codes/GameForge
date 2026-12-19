import java.sql.*;
import java.util.Scanner;
import java.util.regex.Pattern;

public class AuthenticationService {
    private final Scanner sc;

    public AuthenticationService(Scanner sc) {
        this.sc = sc;
    }

    private String color(String shade, String message) {
        String code;
        switch (shade) {
            case "cyan": code = ConsoleColors.CYAN; break;
            case "purple": code = ConsoleColors.PURPLE; break;
            case "green": code = ConsoleColors.GREEN; break;
            case "yellow": code = ConsoleColors.YELLOW; break;
            case "red": code = ConsoleColors.RED; break;
            case "gold": code = ConsoleColors.GOLD; break;
            default: code = ConsoleColors.BLUE;
        }
        return ConsoleColors.paint(code, message);
    }

    private void showWelcomeIntroduction() {
        System.out.println();
        System.out.println(color("cyan", "╔══════════════════════════════════════════════════════════╗"));
        System.out.println(color("gold", "                 WELCOME TO GAMEFORGE"));
        System.out.println(color("cyan", "╠══════════════════════════════════════════════════════════╣"));
        System.out.println("  GameForge is your personal console gaming destination.");
        System.out.println("  Explore exciting games, challenge your skills and");
        System.out.println("  track your scores as you progress through each level.");
        System.out.println("  Earn achievements, take daily challenges and compete");
        System.out.println("  with your own best performance. Your journey starts here!");
        System.out.println(color("cyan", "╚══════════════════════════════════════════════════════════╝"));
        System.out.println(color("yellow", "\nGETTING STARTED"));
        System.out.println("  1. New to GameForge? Register first to create your account.");
        System.out.println("  2. After registration, choose Login and enter your credentials.");
        System.out.println("  3. Already have an account? Skip registration and Login directly.");
        System.out.println("  Your account keeps your game identity and scores together.");
    }

    private boolean confirm(String prompt) {
        while (true) {
            System.out.print(color("purple", prompt));
            String answer = sc.nextLine().trim();
            if ("Y".equalsIgnoreCase(answer) || "YES".equalsIgnoreCase(answer)) return true;
            if ("N".equalsIgnoreCase(answer) || "NO".equalsIgnoreCase(answer)) return false;
            System.out.println(color("red", "Please enter Y or N."));
        }
    }

    public String authenticate() {
        showWelcomeIntroduction();
        if (!confirm("Let's start GameForge? (Y/N): ")) {
            System.out.println(color("yellow", "No problem. Come back whenever you are ready!"));
            return null;
        }

        try {
            Database.initialize();
        } catch (SQLException e) {
            System.out.println(color("red", "Database initialization failed: " + e.getMessage()));
            return null;
        }

        while (true) {
            System.out.println();
            System.out.println(color("cyan", "╔══════════════════════════════════════════════╗"));
            System.out.println(color("gold", "║              GAMEFORGE ACCOUNT               ║"));
            System.out.println(color("cyan", "╠══════════════════════════════════════════════╣"));
            System.out.println(color("green", "║  1. Register                                 ║"));
            System.out.println(color("yellow", "║  2. Login                                    ║"));
            System.out.println(color("red", "║  0. Exit                                     ║"));
            System.out.println(color("cyan", "╚══════════════════════════════════════════════╝"));
            System.out.print(color("purple", "Choose an option: "));

            String choice = sc.nextLine().trim();
            if ("0".equals(choice)) {
                if (confirm("Do you really want to exit GameForge? (Y/N): ")) {
                    System.out.println(color("yellow", "Exiting GameForge. See you next time!"));
                    return null;
                }
                System.out.println(color("green", "Welcome back! Choose Register or Login."));
            } else if ("1".equals(choice)) {
                register();
            } else if ("2".equals(choice)) {
                String username = login();
                if (username != null) return username;
            } else {
                System.out.println(color("red", "Invalid choice. Please select 1, 2, or 0."));
            }
        }
    }

    private void register() {
        System.out.println();
        System.out.println(color("cyan", "========== CREATE GAMEFORGE ACCOUNT =========="));

        System.out.print(color("purple", "Choose username: "));
        String username = sc.nextLine().trim();
        if (!username.matches("[A-Za-z0-9_]{3,20}")) {
            System.out.println(color("red", "Username must be 3-20 characters (letters, digits, underscore)."));
            return;
        }

        System.out.print(color("purple", "Email: "));
        String email = sc.nextLine().trim();
        if (!Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", email)) {
            System.out.println(color("red", "Enter a valid email."));
            return;
        }

        System.out.print(color("purple", "Password (minimum 8 chars): "));
        String pw = sc.nextLine();
        if (pw.length() < 8 || !pw.matches(".*[A-Za-z].*") || !pw.matches(".*[0-9].*")) {
            System.out.println(color("red", "Password needs at least 8 characters, a letter and a number."));
            return;
        }

        System.out.print(color("purple", "Confirm password: "));
        if (!pw.equals(sc.nextLine())) {
            System.out.println(color("red", "Passwords do not match."));
            return;
        }

        String salt = PasswordUtil.newSalt();
        String hash = PasswordUtil.hash(pw, salt);
        String sql = "INSERT INTO users(username,email,password_hash,salt) VALUES(?,?,?,?)";
        try (Connection c = Database.connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, username);
            p.setString(2, email);
            p.setString(3, hash);
            p.setString(4, salt);
            p.executeUpdate();
            System.out.println(color("green", "Registration successful! Please log in."));
        } catch (SQLException e) {
            System.out.println(color("red", "Registration failed: username/email may already exist. " + e.getMessage()));
        }
    }

    private String login() {
        System.out.println();
        System.out.println(color("cyan", "============== GAMEFORGE LOGIN =============="));
        System.out.print(color("purple", "Username or email: "));
        String identity = sc.nextLine().trim();
        System.out.print(color("purple", "Password: "));
        String pw = sc.nextLine();

        // LOWER() keeps this comparison portable and avoids SQLite-only COLLATE syntax.
        String sql = "SELECT username,password_hash,salt FROM users "
                   + "WHERE LOWER(username)=LOWER(?) OR LOWER(email)=LOWER(?)";
        try (Connection c = Database.connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, identity);
            p.setString(2, identity);
            try (ResultSet r = p.executeQuery()) {
                if (r.next() && PasswordUtil.verify(pw, r.getString("salt"), r.getString("password_hash"))) {
                    String username = r.getString("username");
                    System.out.println(color("green", "Login successful. Welcome, " + username + "!"));
                    return username;
                }
            }
        } catch (SQLException e) {
            System.out.println(color("red", "Login error: " + e.getMessage()));
            return null;
        }
        System.out.println(color("red", "Invalid credentials."));
        return null;
    }
}
