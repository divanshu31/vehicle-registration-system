package com.vrs;

import com.vrs.model.VehicleLicensing;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the VehicleLicensing class.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class VehicleLicensingTest {

    // ── Test Case 1: License issued to eligible applicant ──
    @Test
    @Order(1)
    @DisplayName("TC-13: License should be issued to applicant aged 18+")
    void testProvideLicenseToEligibleCandidate() {
        VehicleLicensing licensing = new VehicleLicensing(22, "Divanshu", "Vellore, TN");
        boolean result = licensing.provideLicenseToDrive();

        assertTrue(result, "License should be issued to eligible applicant");
        assertTrue(licensing.isLicenseIssued(), "License issued flag should be true");
        assertNotNull(licensing.getLicenseNumber(), "License number should be assigned");
    }

    // ── Test Case 2: License denied to underage applicant ──
    @Test
    @Order(2)
    @DisplayName("TC-14: License should be denied to applicant under 18")
    void testRejectUnderageCandidate() {
        VehicleLicensing licensing = new VehicleLicensing(16, "Minor Student", "Chennai, TN");
        boolean result = licensing.provideLicenseToDrive();

        assertFalse(result, "License should not be issued to underage applicant");
        assertFalse(licensing.isLicenseIssued(), "License issued flag should be false");
    }

    // ── Test Case 3: License denied with empty name ──
    @Test
    @Order(3)
    @DisplayName("TC-15: License should be denied with empty name")
    void testRejectEmptyName() {
        VehicleLicensing licensing = new VehicleLicensing(25, "", "Some Address");
        boolean result = licensing.provideLicenseToDrive();

        assertFalse(result, "License should not be issued without a name");
    }

    // ── Test Case 4: Boundary age test (exactly 18) ──
    @Test
    @Order(4)
    @DisplayName("TC-16: License should be issued to applicant exactly 18 years old")
    void testBoundaryAge18() {
        VehicleLicensing licensing = new VehicleLicensing(18, "Boundary Applicant", "Bangalore");
        boolean result = licensing.provideLicenseToDrive();

        assertTrue(result, "License should be issued to applicant who is exactly 18");
    }
}
