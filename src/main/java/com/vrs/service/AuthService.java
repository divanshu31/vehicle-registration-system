package com.vrs.service;

import com.vrs.model.LoginSignUp;

/**
 * AuthService provides authentication services for the Vehicle Registration System.
 * Acts as a facade over the LoginSignUp model.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class AuthService {

    private LoginSignUp currentUser;
    private boolean authenticated;

    public AuthService() {
        this.authenticated = false;
    }

    /**
     * Registers a new user with the given email and password.
     * 
     * @param email    user email
     * @param password user password
     * @return true if registration succeeds
     */
    public boolean registerUser(String email, String password) {
        LoginSignUp user = new LoginSignUp(email, password);
        boolean result = user.signUp();
        if (result) {
            this.currentUser = user;
        }
        return result;
    }

    /**
     * Authenticates a user with the given credentials.
     * 
     * @param email    user email
     * @param password user password
     * @return true if authentication succeeds
     */
    public boolean authenticateUser(String email, String password) {
        LoginSignUp user = new LoginSignUp(email, password);
        boolean result = user.login();
        if (result) {
            this.currentUser = user;
            this.authenticated = true;
        }
        return result;
    }

    /**
     * Logs out the current user.
     */
    public void logout() {
        if (currentUser != null) {
            System.out.println("[Auth] User '" + currentUser.getName() + "' logged out.");
        }
        this.currentUser = null;
        this.authenticated = false;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public LoginSignUp getCurrentUser() {
        return currentUser;
    }
}
