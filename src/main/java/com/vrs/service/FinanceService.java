package com.vrs.service;

import com.vrs.model.Finance;

/**
 * FinanceService provides high-level financial operations.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class FinanceService {

    private final Finance finance;

    public FinanceService(Finance finance) {
        this.finance = finance;
    }

    /**
     * Generates a complete financial report.
     * 
     * @return formatted report string
     */
    public String generateReport() {
        return finance.betterDecisionMaking();
    }

    /**
     * Allocates funds for infrastructure development.
     * 
     * @param amount  the amount to allocate
     * @param purpose the purpose of allocation
     * @return true if allocation succeeds
     */
    public boolean allocateFunds(double amount, String purpose) {
        return finance.economicDevelopment(amount, purpose);
    }

    /**
     * Gets the current balance.
     */
    public double getCurrentBalance() {
        return finance.getBalance();
    }
}
