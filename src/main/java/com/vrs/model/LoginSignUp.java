package com.vrs.model;

import java.util.HashMap;
import java.util.Map;

/**
 * LoginSignUp class represents the authentication module of the Vehicle Registration System.
 * 
 * From the class diagram:
 *   / Name       : string   (derived — computed from emailId)
 *   + emailId    : varchar   (public)
 *   - password   : varchar   (private)
 * 
 * Methods: Login(), SignUp()
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class LoginSignUp {

    // ── Simulated user store (acts as an in-memory database) ──
    private static final Map<String, String> userStore = new HashMap<>();

    // ── Attributes ──
    private String name;        // Derived (/) — computed from emailId prefix
    private String emailId;     // Public  (+)
    private String password;    // Private (-)

    // ── Constructors ──
    public LoginSignUp() {
    }

    public LoginSignUp(String emailId, String password) {
        this.emailId = emailId;
        this.password = password;
        this.name = deriveName(emailId);  // derived attribute
    }

    // ── Derived attribute logic ──
    /**
     * Derives the user's display name from the email address.
     * e.g., "divanshu@example.com" → "divanshu"
     */
    private String deriveName(String emailId) {
        if (emailId == null || !emailId.contains("@")) {
            return "Unknown";
        }
        return emailId.substring(0, emailId.indexOf('@'));
    }

    // ── Core Methods (from class diagram) ──

    /**
     * Registers a new user into the system.
     * 
     * @return true if sign-up is successful, false if user already exists or input is invalid
     */
    public boolean signUp() {
        if (emailId == null || emailId.isBlank() || password == null || password.isBlank()) {
            System.out.println("[SignUp] ERROR: Email and password must not be empty.");
            return false;
        }
        if (password.length() < 6) {
            System.out.println("[SignUp] ERROR: Password must be at least 6 characters.");
            return false;
        }
        if (userStore.containsKey(emailId)) {
            System.out.println("[SignUp] ERROR: User with email '" + emailId + "' already exists.");
            return false;
        }

        userStore.put(emailId, password);
        this.name = deriveName(emailId);
        System.out.println("[SignUp] SUCCESS: User '" + name + "' registered successfully.");
        return true;
    }

    /**
     * Authenticates a user against the stored credentials.
     * 
     * @return true if login is successful, false otherwise
     */
    public boolean login() {
        if (emailId == null || password == null) {
            System.out.println("[Login] ERROR: Email and password must not be null.");
            return false;
        }

        String storedPassword = userStore.get(emailId);
        if (storedPassword != null && storedPassword.equals(password)) {
            this.name = deriveName(emailId);
            System.out.println("[Login] SUCCESS: Welcome back, " + name + "!");
            return true;
        }

        System.out.println("[Login] FAILED: Invalid credentials for '" + emailId + "'.");
        return false;
    }

    // ── Getters & Setters ──

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
        this.name = deriveName(emailId);
    }

    // Password has no public getter (private attribute in diagram)
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Clears all registered users. Useful for testing.
     */
    public static void clearUserStore() {
        userStore.clear();
    }

    @Override
    public String toString() {
        return "LoginSignUp{name='" + name + "', emailId='" + emailId + "'}";
    }
}
