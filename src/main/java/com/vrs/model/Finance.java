package com.vrs.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Finance class handles the financial operations of the Vehicle Registration System.
 * 
 * From the class diagram:
 *   - Balance  : Rupee   (private)
 *   - Database : (private)
 * 
 * Methods: Pooling of funds, Economic development, Better decision making
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class Finance {

    // -- Attributes (as per class diagram) --
    private double balance;                          // Private (-) Balance in Rupees
    private final List<String> database;             // Private (-) Transaction records

    // -- Constructors --
    public Finance() {
        this.balance = 0.0;
        this.database = new ArrayList<>();
    }

    public Finance(double initialBalance) {
        this.balance = initialBalance;
        this.database = new ArrayList<>();
        addRecord("INIT", "Initial balance set to Rs." + initialBalance);
    }

    // -- Core Methods (from class diagram) --

    /**
     * Pooling of funds - Collects registration fees and adds them to the pool.
     * 
     * @param amount the amount to add to the fund pool (in Rupees)
     * @param source description of the fund source
     * @return true if funds were pooled successfully
     */
    public boolean poolingOfFunds(double amount, String source) {
        if (amount <= 0) {
            System.out.println("[Finance] ERROR: Amount must be positive. Received: Rs." + amount);
            return false;
        }

        balance += amount;
        String record = "CREDIT Rs." + String.format("%.2f", amount) + " from " + source;
        addRecord("POOL", record);
        System.out.println("[Finance] " + record + " | New Balance: Rs." + String.format("%.2f", balance));
        return true;
    }

    /**
     * Economic development - Allocates funds for development activities.
     * 
     * @param amount the amount to allocate for development
     * @param purpose the purpose of the allocation
     * @return true if allocation is successful, false if insufficient funds
     */
    public boolean economicDevelopment(double amount, String purpose) {
        if (amount <= 0) {
            System.out.println("[Finance] ERROR: Allocation amount must be positive.");
            return false;
        }

        if (amount > balance) {
            System.out.println("[Finance] ERROR: Insufficient funds. Balance: Rs." + 
                             String.format("%.2f", balance) + ", Requested: Rs." + String.format("%.2f", amount));
            return false;
        }

        balance -= amount;
        String record = "DEBIT Rs." + String.format("%.2f", amount) + " for " + purpose;
        addRecord("DEV", record);
        System.out.println("[Finance] " + record + " | Remaining: Rs." + String.format("%.2f", balance));
        return true;
    }

    /**
     * Better decision making - Generates a financial summary report 
     * to support data-driven decisions.
     * 
     * @return a formatted financial summary string
     */
    public String betterDecisionMaking() {
        StringBuilder report = new StringBuilder();
        report.append("\n  +------------------------------------------+\n");
        report.append("  |        FINANCIAL SUMMARY REPORT          |\n");
        report.append("  +------------------------------------------+\n");
        report.append("  |  Current Balance : Rs.").append(String.format("%-17.2f", balance)).append("  |\n");
        report.append("  |  Total Records   : ").append(String.format("%-20d", database.size())).append("  |\n");
        report.append("  +------------------------------------------+\n");
        report.append("  |  Recent Transactions:                    |\n");

        int start = Math.max(0, database.size() - 5);
        for (int i = start; i < database.size(); i++) {
            String entry = database.get(i);
            if (entry.length() > 40) entry = entry.substring(0, 37) + "...";
            report.append("  |  ").append(String.format("%-40s", entry)).append("  |\n");
        }

        report.append("  +------------------------------------------+");
        
        System.out.println("[Finance] Decision report generated.");
        return report.toString();
    }

    // -- Helper --
    private void addRecord(String type, String entry) {
        database.add("[" + type + "] " + entry);
    }

    // -- Getters --

    public double getBalance() {
        return balance;
    }

    public List<String> getDatabase() {
        return new ArrayList<>(database);  // return copy for encapsulation
    }

    public int getTransactionCount() {
        return database.size();
    }

    @Override
    public String toString() {
        return "Finance{balance=Rs." + String.format("%.2f", balance) + 
               ", transactions=" + database.size() + "}";
    }
}
