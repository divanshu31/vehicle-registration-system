package com.vrs.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * VehicleRegistration handles the registration of vehicles in the system.
 * 
 * From the class diagram:
 *   # vehicleDetails : string  (protected)
 *   + owner          : string  (public)
 * 
 * Methods: Register vehicle, Get details and verify details
 * Output:  Vehicle Permit
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class VehicleRegistration {

    // ── Attributes (as per class diagram) ──
    protected String vehicleDetails;  // Protected (#)
    public String owner;              // Public (+)

    // ── Internal state ──
    private final List<VehiclePermit> issuedPermits;

    // ── Constructors ──
    public VehicleRegistration() {
        this.issuedPermits = new ArrayList<>();
    }

    public VehicleRegistration(String vehicleDetails, String owner) {
        this.vehicleDetails = vehicleDetails;
        this.owner = owner;
        this.issuedPermits = new ArrayList<>();
    }

    // ── Core Methods (from class diagram) ──

    /**
     * Registers the vehicle and issues a Vehicle Permit.
     * Verifies details before registration.
     * 
     * @return VehiclePermit if registration is successful, null otherwise
     */
    public VehiclePermit registerVehicle() {
        System.out.println("[Registration] Initiating vehicle registration...");

        // Verify details first
        if (!getDetailsAndVerify()) {
            System.out.println("[Registration] FAILED: Vehicle details verification failed.");
            return null;
        }

        // Generate permit
        String permitId = "VRS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        VehiclePermit permit = new VehiclePermit(permitId, vehicleDetails, owner);
        issuedPermits.add(permit);

        System.out.println("[Registration] SUCCESS: Vehicle registered. Permit ID: " + permitId);
        return permit;
    }

    /**
     * Gets and verifies the vehicle details.
     * Checks that vehicle details and owner are valid and non-empty.
     * 
     * @return true if all details are valid, false otherwise
     */
    public boolean getDetailsAndVerify() {
        System.out.println("[Registration] Verifying vehicle details...");

        if (vehicleDetails == null || vehicleDetails.isBlank()) {
            System.out.println("[Registration] ERROR: Vehicle details cannot be empty.");
            return false;
        }

        if (owner == null || owner.isBlank()) {
            System.out.println("[Registration] ERROR: Owner name cannot be empty.");
            return false;
        }

        if (vehicleDetails.length() < 3) {
            System.out.println("[Registration] ERROR: Vehicle details too short.");
            return false;
        }

        System.out.println("[Registration] Vehicle details verified successfully.");
        return true;
    }

    // ── Getters & Setters ──

    public String getVehicleDetails() {
        return vehicleDetails;
    }

    public void setVehicleDetails(String vehicleDetails) {
        this.vehicleDetails = vehicleDetails;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public List<VehiclePermit> getIssuedPermits() {
        return new ArrayList<>(issuedPermits);
    }

    @Override
    public String toString() {
        return "VehicleRegistration{vehicleDetails='" + vehicleDetails + "', owner='" + owner + 
               "', permitsIssued=" + issuedPermits.size() + "}";
    }
}
