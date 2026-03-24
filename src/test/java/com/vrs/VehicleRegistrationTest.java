package com.vrs;

import com.vrs.model.VehiclePermit;
import com.vrs.model.VehicleRegistration;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the VehicleRegistration class.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class VehicleRegistrationTest {

    // ── Test Case 1: Successful Vehicle Registration ──
    @Test
    @Order(1)
    @DisplayName("TC-08: Register vehicle should return a valid permit")
    void testRegisterVehicleGeneratesPermit() {
        VehicleRegistration reg = new VehicleRegistration("Honda City 2024 - KA01AB1234", "Divanshu");
        VehiclePermit permit = reg.registerVehicle();

        assertNotNull(permit, "Permit should be generated for valid registration");
        assertTrue(permit.isValid(), "Newly issued permit should be valid");
        assertTrue(permit.getPermitId().startsWith("VRS-"), "Permit ID should start with VRS-");
    }

    // ── Test Case 2: Verify Vehicle Details ──
    @Test
    @Order(2)
    @DisplayName("TC-09: Verification should pass for valid details")
    void testVerifyValidVehicleDetails() {
        VehicleRegistration reg = new VehicleRegistration("Maruti Swift 2023", "Rahul");
        boolean result = reg.getDetailsAndVerify();

        assertTrue(result, "Verification should pass for valid vehicle details");
    }

    // ── Test Case 3: Registration with empty vehicle details ──
    @Test
    @Order(3)
    @DisplayName("TC-10: Registration should fail with empty vehicle details")
    void testRegisterWithEmptyDetails() {
        VehicleRegistration reg = new VehicleRegistration("", "Divanshu");
        VehiclePermit permit = reg.registerVehicle();

        assertNull(permit, "Permit should not be generated for empty vehicle details");
    }

    // ── Test Case 4: Registration with no owner ──
    @Test
    @Order(4)
    @DisplayName("TC-11: Registration should fail with empty owner name")
    void testRegisterWithEmptyOwner() {
        VehicleRegistration reg = new VehicleRegistration("Honda City 2024", "");
        VehiclePermit permit = reg.registerVehicle();

        assertNull(permit, "Permit should not be generated for empty owner name");
    }

    // ── Test Case 5: Permit details match registration ──
    @Test
    @Order(5)
    @DisplayName("TC-12: Permit details should match the registration input")
    void testPermitDetailsMatchRegistration() {
        String vehicleDetails = "Toyota Innova 2024 - TN01XY9876";
        String ownerName = "Divanshu Manchanda";
        VehicleRegistration reg = new VehicleRegistration(vehicleDetails, ownerName);
        VehiclePermit permit = reg.registerVehicle();

        assertNotNull(permit);
        assertEquals(vehicleDetails, permit.getVehicleDetails());
        assertEquals(ownerName, permit.getOwnerName());
    }
}
