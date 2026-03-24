package com.vrs;

import com.vrs.model.Finance;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Finance class.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class FinanceTest {

    // ── Test Case 1: Pooling of Funds ──
    @Test
    @Order(1)
    @DisplayName("TC-17: Pooling of funds should increase balance")
    void testPoolingOfFunds() {
        Finance finance = new Finance(1000.00);
        boolean result = finance.poolingOfFunds(500.00, "Registration Fee");

        assertTrue(result, "Pooling should succeed with positive amount");
        assertEquals(1500.00, finance.getBalance(), 0.01, "Balance should increase by pooled amount");
    }

    // ── Test Case 2: Economic Development (fund allocation) ──
    @Test
    @Order(2)
    @DisplayName("TC-18: Economic development should deduct from balance")
    void testEconomicDevelopment() {
        Finance finance = new Finance(5000.00);
        boolean result = finance.economicDevelopment(2000.00, "Road Development");

        assertTrue(result, "Allocation should succeed with sufficient funds");
        assertEquals(3000.00, finance.getBalance(), 0.01, "Balance should decrease by allocated amount");
    }

    // ── Test Case 3: Insufficient funds ──
    @Test
    @Order(3)
    @DisplayName("TC-19: Allocation should fail with insufficient balance")
    void testInsufficientFunds() {
        Finance finance = new Finance(100.00);
        boolean result = finance.economicDevelopment(500.00, "Overspend");

        assertFalse(result, "Allocation should fail when balance is insufficient");
        assertEquals(100.00, finance.getBalance(), 0.01, "Balance should remain unchanged");
    }

    // ── Test Case 4: Decision report generation ──
    @Test
    @Order(4)
    @DisplayName("TC-20: Better decision making should generate a report")
    void testBetterDecisionMaking() {
        Finance finance = new Finance(10000.00);
        finance.poolingOfFunds(500.00, "Fee 1");
        finance.poolingOfFunds(300.00, "Fee 2");

        String report = finance.betterDecisionMaking();

        assertNotNull(report, "Report should not be null");
        assertFalse(report.isEmpty(), "Report should not be empty");
        assertTrue(report.contains("FINANCIAL SUMMARY"), "Report should contain title");
    }

    // ── Test Case 5: Negative amount pooling ──
    @Test
    @Order(5)
    @DisplayName("TC-21: Pooling negative amount should fail")
    void testPoolingNegativeAmount() {
        Finance finance = new Finance(1000.00);
        boolean result = finance.poolingOfFunds(-200.00, "Invalid");

        assertFalse(result, "Pooling should reject negative amounts");
        assertEquals(1000.00, finance.getBalance(), 0.01, "Balance should remain unchanged");
    }
}
