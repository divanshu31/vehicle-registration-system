package com.vrs;

import com.vrs.model.LoginSignUp;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the LoginSignUp class.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginSignUpTest {

    @BeforeEach
    void setUp() {
        LoginSignUp.clearUserStore();
    }

    // ── Test Case 1: Successful Sign Up ──
    @Test
    @Order(1)
    @DisplayName("TC-01: Sign up should succeed with valid email and password")
    void testSignUpWithValidCredentials() {
        LoginSignUp user = new LoginSignUp("divanshu@vit.ac.in", "SecurePass123");
        boolean result = user.signUp();

        assertTrue(result, "Sign up should succeed with valid credentials");
        assertEquals("divanshu", user.getName(), "Name should be derived from email");
    }

    // ── Test Case 2: Login with Valid Credentials ──
    @Test
    @Order(2)
    @DisplayName("TC-02: Login should succeed after valid sign up")
    void testLoginWithValidCredentials() {
        // First, register the user
        LoginSignUp signUpUser = new LoginSignUp("divanshu@vit.ac.in", "SecurePass123");
        signUpUser.signUp();

        // Now login with same credentials
        LoginSignUp loginUser = new LoginSignUp("divanshu@vit.ac.in", "SecurePass123");
        boolean result = loginUser.login();

        assertTrue(result, "Login should succeed with correct credentials");
    }

    // ── Test Case 3: Login with Invalid Credentials ──
    @Test
    @Order(3)
    @DisplayName("TC-03: Login should fail with wrong password")
    void testLoginWithInvalidCredentials() {
        // Register user
        LoginSignUp signUpUser = new LoginSignUp("divanshu@vit.ac.in", "SecurePass123");
        signUpUser.signUp();

        // Attempt login with wrong password
        LoginSignUp loginUser = new LoginSignUp("divanshu@vit.ac.in", "WrongPassword");
        boolean result = loginUser.login();

        assertFalse(result, "Login should fail with incorrect password");
    }

    // ── Test Case 4: Duplicate Sign Up ──
    @Test
    @Order(4)
    @DisplayName("TC-04: Duplicate sign up with same email should fail")
    void testDuplicateSignUp() {
        LoginSignUp user1 = new LoginSignUp("divanshu@vit.ac.in", "Pass123456");
        assertTrue(user1.signUp(), "First sign up should succeed");

        LoginSignUp user2 = new LoginSignUp("divanshu@vit.ac.in", "AnotherPass");
        assertFalse(user2.signUp(), "Duplicate sign up should fail");
    }

    // ── Test Case 5: Sign Up with short password ──
    @Test
    @Order(5)
    @DisplayName("TC-05: Sign up should fail with password shorter than 6 characters")
    void testSignUpWithShortPassword() {
        LoginSignUp user = new LoginSignUp("test@email.com", "12345");
        boolean result = user.signUp();

        assertFalse(result, "Sign up should fail with short password");
    }

    // ── Additional Tests ──
    @Test
    @Order(6)
    @DisplayName("TC-06: Sign up should fail with empty email")
    void testSignUpWithEmptyEmail() {
        LoginSignUp user = new LoginSignUp("", "ValidPass123");
        assertFalse(user.signUp(), "Sign up should fail with empty email");
    }

    @Test
    @Order(7)
    @DisplayName("TC-07: Name derivation should work correctly")
    void testNameDerivation() {
        LoginSignUp user = new LoginSignUp("john.doe@example.com", "Pass123456");
        user.signUp();
        assertEquals("john.doe", user.getName(), "Name should be email prefix before @");
    }
}
