package com.vrs;

import com.vrs.model.*;
import com.vrs.service.*;
import java.util.Scanner;

/**
 * Main class - Entry point for the Vehicle Registration System.
 * Provides an interactive console-based menu for demonstrating all features.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class Main {

    // Shared state across the application
    private static AuthService authService = new AuthService();
    private static Finance finance = new Finance(10000.00);
    private static RegistrationService regService = new RegistrationService(finance);
    private static LicensingService licService = new LicensingService();
    private static FinanceService finService = new FinanceService(finance);
    private static Scanner scanner = new Scanner(System.in);
    private static boolean isLoggedIn = false;

    public static void main(String[] args) {
        printBanner();

        boolean running = true;
        while (running) {
            if (!isLoggedIn) {
                running = showAuthMenu();
            } else {
                running = showMainMenu();
            }
        }

        System.out.println("\n============================================");
        System.out.println("  Thank you for using the Vehicle");
        System.out.println("  Registration System!");
        System.out.println("  DevOps Project - MACSE639");
        System.out.println("  Divanshu Manchanda (25MCS0009)");
        System.out.println("============================================\n");
        scanner.close();
        System.exit(0);
    }

    /**
     * Displays the application banner.
     */
    private static void printBanner() {
        System.out.println("============================================");
        System.out.println("   VEHICLE REGISTRATION SYSTEM v2.0.0");
        System.out.println("   DevOps Project - MACSE639");
        System.out.println("   Divanshu Manchanda (25MCS0009)");
        System.out.println("============================================");
        System.out.println();
    }

    /**
     * Shows the authentication menu (Login / Sign Up).
     * @return true to keep running, false to exit
     */
    private static boolean showAuthMenu() {
        System.out.println("--------------------------------------------");
        System.out.println("         AUTHENTICATION MENU");
        System.out.println("--------------------------------------------");
        System.out.println("  1. Sign Up (Create Account)");
        System.out.println("  2. Login");
        System.out.println("  3. Quick Demo (Auto Login)");
        System.out.println("  0. Exit");
        System.out.println("--------------------------------------------");
        System.out.println("  Enter your choice: ");
        
        int choice = readInt();

        switch (choice) {
            case 1:
                handleSignUp();
                break;
            case 2:
                handleLogin();
                break;
            case 3:
                handleQuickDemo();
                break;
            case 0:
                return false;
            default:
                System.out.println("\n  [!] Invalid choice. Please try again.\n");
        }
        return true;
    }

    /**
     * Shows the main application menu after login.
     * @return true to keep running, false to exit
     */
    private static boolean showMainMenu() {
        System.out.println("\n--------------------------------------------");
        System.out.println("           MAIN MENU");
        System.out.println("  Logged in as: " + authService.getCurrentUser().getName());
        System.out.println("--------------------------------------------");
        System.out.println("  1. Register a Vehicle");
        System.out.println("  2. Apply for Driving License");
        System.out.println("  3. View Financial Report");
        System.out.println("  4. Allocate Funds");
        System.out.println("  5. Run Complete Demo");
        System.out.println("  6. Logout");
        System.out.println("  0. Exit");
        System.out.println("--------------------------------------------");
        System.out.println("  Enter your choice: ");

        int choice = readInt();

        switch (choice) {
            case 1:
                handleVehicleRegistration();
                break;
            case 2:
                handleLicenseApplication();
                break;
            case 3:
                handleFinancialReport();
                break;
            case 4:
                handleFundAllocation();
                break;
            case 5:
                handleCompleteDemo();
                break;
            case 6:
                handleLogout();
                break;
            case 0:
                return false;
            default:
                System.out.println("\n  [!] Invalid choice. Please try again.\n");
        }
        return true;
    }

    // ========================================================
    // Authentication Handlers
    // ========================================================

    private static void handleSignUp() {
        System.out.println("\n--- SIGN UP ---");
        System.out.println("  Enter Email ID: ");
        String email = scanner.nextLine().trim();
        System.out.println("  Enter Password (min 6 chars): ");
        String password = scanner.nextLine().trim();

        boolean result = authService.registerUser(email, password);
        if (result) {
            System.out.println("  [OK] Account created! Please login now.\n");
        } else {
            System.out.println("  [FAIL] Sign up failed. Try again.\n");
        }
    }

    private static void handleLogin() {
        System.out.println("\n--- LOGIN ---");
        System.out.println("  Enter Email ID: ");
        String email = scanner.nextLine().trim();
        System.out.println("  Enter Password: ");
        String password = scanner.nextLine().trim();

        boolean result = authService.authenticateUser(email, password);
        if (result) {
            isLoggedIn = true;
            System.out.println("  [OK] Login successful! Welcome, " 
                + authService.getCurrentUser().getName() + "!\n");
        } else {
            System.out.println("  [FAIL] Invalid credentials.\n");
        }
    }

    private static void handleQuickDemo() {
        System.out.println("\n--- QUICK DEMO: Auto Sign Up + Login ---");
        String demoEmail = "divanshu@vit.ac.in";
        String demoPassword = "SecurePass123";

        System.out.println("  Creating demo account: " + demoEmail);
        authService.registerUser(demoEmail, demoPassword);

        System.out.println("  Logging in...");
        boolean result = authService.authenticateUser(demoEmail, demoPassword);
        if (result) {
            isLoggedIn = true;
            System.out.println("  [OK] Quick demo login successful!\n");
        }
    }

    private static void handleLogout() {
        authService.logout();
        isLoggedIn = false;
        System.out.println("  [OK] You have been logged out.\n");
    }

    // ========================================================
    // Vehicle Registration Handler
    // ========================================================

    private static void handleVehicleRegistration() {
        System.out.println("\n============================================");
        System.out.println("      VEHICLE REGISTRATION");
        System.out.println("============================================");
        System.out.println("  Enter Vehicle Details (e.g., Honda City 2024 - KA01AB1234): ");
        String vehicleDetails = scanner.nextLine().trim();
        System.out.println("  Enter Owner Name: ");
        String ownerName = scanner.nextLine().trim();

        VehiclePermit permit = regService.processRegistration(vehicleDetails, ownerName);

        if (permit != null) {
            System.out.println("\n  --- PERMIT ISSUED ---");
            System.out.println(permit);
        } else {
            System.out.println("  [FAIL] Vehicle registration failed.\n");
        }
    }

    // ========================================================
    // License Application Handler
    // ========================================================

    private static void handleLicenseApplication() {
        System.out.println("\n============================================");
        System.out.println("      DRIVING LICENSE APPLICATION");
        System.out.println("============================================");
        System.out.println("  Enter Applicant Name: ");
        String name = scanner.nextLine().trim();
        System.out.println("  Enter Age: ");
        int age = readInt();
        System.out.println("  Enter Address: ");
        String address = scanner.nextLine().trim();
        System.out.println("  Enter Examination Score (0-100): ");
        int score = readInt();

        boolean result = licService.processLicenseApplication(name, age, address, score);

        if (result) {
            System.out.println("  [OK] Driving license issued successfully!\n");
        } else {
            System.out.println("  [FAIL] License application was denied.\n");
        }
    }

    // ========================================================
    // Finance Handlers
    // ========================================================

    private static void handleFinancialReport() {
        System.out.println("\n============================================");
        System.out.println("      FINANCIAL REPORT");
        System.out.println("============================================");
        System.out.println("  Current Balance: Rs." + String.format("%.2f", finService.getCurrentBalance()));
        System.out.println(finService.generateReport());
    }

    private static void handleFundAllocation() {
        System.out.println("\n============================================");
        System.out.println("      FUND ALLOCATION");
        System.out.println("============================================");
        System.out.println("  Current Balance: Rs." + String.format("%.2f", finService.getCurrentBalance()));
        System.out.println("  Enter Amount to Allocate: ");
        double amount = readDouble();
        System.out.println("  Enter Purpose: ");
        String purpose = scanner.nextLine().trim();

        boolean result = finService.allocateFunds(amount, purpose);
        if (result) {
            System.out.println("  [OK] Funds allocated successfully!");
            System.out.println("  New Balance: Rs." + String.format("%.2f", finService.getCurrentBalance()) + "\n");
        } else {
            System.out.println("  [FAIL] Fund allocation failed.\n");
        }
    }

    // ========================================================
    // Complete Demo - Runs all features automatically
    // ========================================================

    private static void handleCompleteDemo() {
        System.out.println("\n============================================");
        System.out.println("   RUNNING COMPLETE SYSTEM DEMO");
        System.out.println("============================================");

        // --- Step 1: Vehicle Registration ---
        System.out.println("\n--- STEP 1: Vehicle Registration ---\n");

        VehiclePermit permit1 = regService.processRegistration(
            "Honda City 2024 - KA01AB1234", "Divanshu Manchanda");
        if (permit1 != null) {
            System.out.println("\n" + permit1);
        }

        VehiclePermit permit2 = regService.processRegistration(
            "Royal Enfield Classic 350 - KA02CD5678", "Rahul Sharma");
        if (permit2 != null) {
            System.out.println("\n" + permit2);
        }

        // --- Step 2: Driving License Applications ---
        System.out.println("\n--- STEP 2: Driving License Applications ---\n");

        // Eligible candidate
        System.out.println("Application 1: Eligible candidate (Age 22, Score 85)");
        licService.processLicenseApplication("Divanshu Manchanda", 22, "Vellore, Tamil Nadu", 85);

        // Underage candidate
        System.out.println("\nApplication 2: Underage candidate (Age 16, Score 75)");
        licService.processLicenseApplication("Minor Applicant", 16, "Chennai, Tamil Nadu", 75);

        // Failed exam candidate
        System.out.println("\nApplication 3: Failed exam candidate (Age 25, Score 40)");
        licService.processLicenseApplication("Failed Candidate", 25, "Bangalore, Karnataka", 40);

        // --- Step 3: Fund Allocation ---
        System.out.println("\n--- STEP 3: Fund Allocation ---\n");
        finService.allocateFunds(2000.00, "Road Infrastructure Development");
        finService.allocateFunds(1500.00, "Traffic Signal Installation");

        // --- Step 4: Financial Report ---
        System.out.println("\n--- STEP 4: Financial Report ---");
        System.out.println(finService.generateReport());

        // --- Summary ---
        System.out.println("\n============================================");
        System.out.println("           SYSTEM SUMMARY");
        System.out.println("============================================");
        System.out.println("  Authenticated User : " + authService.getCurrentUser().getName());
        System.out.println("  Vehicles Registered: 2");
        System.out.println("  Licenses Issued    : 1 (of 3 applications)");
        System.out.println("  Current Balance    : Rs." + String.format("%.2f", finService.getCurrentBalance()));
        System.out.println("============================================\n");

        System.out.println("  [OK] Complete demo finished successfully!\n");
    }

    // ========================================================
    // Utility Methods
    // ========================================================

    /**
     * Safely reads an integer from console input.
     */
    private static int readInt() {
        try {
            String line = scanner.nextLine().trim();
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("  [!] Invalid number. Using 0.");
            return 0;
        }
    }

    /**
     * Safely reads a double from console input.
     */
    private static double readDouble() {
        try {
            String line = scanner.nextLine().trim();
            return Double.parseDouble(line);
        } catch (NumberFormatException e) {
            System.out.println("  [!] Invalid number. Using 0.0.");
            return 0.0;
        }
    }
}
