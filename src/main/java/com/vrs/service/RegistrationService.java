package com.vrs.service;

import com.vrs.model.Finance;
import com.vrs.model.VehiclePermit;
import com.vrs.model.VehicleRegistration;

/**
 * RegistrationService coordinates vehicle registration and finance operations.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class RegistrationService {

    private final Finance finance;
    private static final double REGISTRATION_FEE = 500.00; // in Rupees

    public RegistrationService(Finance finance) {
        this.finance = finance;
    }

    /**
     * Registers a vehicle, collects the registration fee, and issues a permit.
     * 
     * @param vehicleDetails details of the vehicle to register
     * @param ownerName      name of the vehicle owner
     * @return VehiclePermit if successful, null otherwise
     */
    public VehiclePermit processRegistration(String vehicleDetails, String ownerName) {
        System.out.println("\n============================================");
        System.out.println("  VEHICLE REGISTRATION PROCESS");
        System.out.println("============================================");

        // Step 1: Create registration
        VehicleRegistration registration = new VehicleRegistration(vehicleDetails, ownerName);

        // Step 2: Register vehicle & get permit
        VehiclePermit permit = registration.registerVehicle();

        if (permit != null) {
            // Step 3: Collect registration fee into finance pool
            finance.poolingOfFunds(REGISTRATION_FEE, "Vehicle Registration - " + ownerName);
            System.out.println("[Service] Registration fee of Rs." + REGISTRATION_FEE + " collected.");
        }

        return permit;
    }

    /**
     * Gets the current registration fee.
     */
    public static double getRegistrationFee() {
        return REGISTRATION_FEE;
    }
}
