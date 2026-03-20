package com.vrs.model;

import java.time.LocalDate;

/**
 * VehiclePermit represents a permit issued upon successful vehicle registration.
 * This is the output entity produced by the Vehicle Registration process.
 * 
 * @author Divanshu Manchanda (25MCS0009)
 */
public class VehiclePermit {

    private String permitId;
    private String vehicleDetails;
    private String ownerName;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private boolean valid;

    // -- Constructors --
    public VehiclePermit() {
        this.valid = false;
    }

    public VehiclePermit(String permitId, String vehicleDetails, String ownerName) {
        this.permitId = permitId;
        this.vehicleDetails = vehicleDetails;
        this.ownerName = ownerName;
        this.issueDate = LocalDate.now();
        this.expiryDate = issueDate.plusYears(1); // Permit valid for 1 year
        this.valid = true;
    }

    // -- Methods --

    /**
     * Checks whether this permit is currently valid.
     * A permit is valid if it has been marked valid and has not expired.
     */
    public boolean isValid() {
        return valid && expiryDate != null && !LocalDate.now().isAfter(expiryDate);
    }

    /**
     * Revokes this permit.
     */
    public void revoke() {
        this.valid = false;
        System.out.println("[Permit] Permit " + permitId + " has been revoked.");
    }

    // -- Getters & Setters --

    public String getPermitId() {
        return permitId;
    }

    public void setPermitId(String permitId) {
        this.permitId = permitId;
    }

    public String getVehicleDetails() {
        return vehicleDetails;
    }

    public void setVehicleDetails(String vehicleDetails) {
        this.vehicleDetails = vehicleDetails;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public boolean getValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    @Override
    public String toString() {
        return "  +--------------------------------------+\n" +
               "  |        VEHICLE PERMIT                |\n" +
               "  +--------------------------------------+\n" +
               "  |  Permit ID : " + padRight(permitId, 22) + "  |\n" +
               "  |  Vehicle   : " + padRight(vehicleDetails, 22) + "  |\n" +
               "  |  Owner     : " + padRight(ownerName, 22) + "  |\n" +
               "  |  Issued    : " + padRight(String.valueOf(issueDate), 22) + "  |\n" +
               "  |  Expires   : " + padRight(String.valueOf(expiryDate), 22) + "  |\n" +
               "  |  Status    : " + padRight(isValid() ? "ACTIVE" : "INVALID", 22) + "  |\n" +
               "  +--------------------------------------+";
    }

    private String padRight(String text, int length) {
        if (text == null) text = "N/A";
        return String.format("%-" + length + "s", text);
    }
}
